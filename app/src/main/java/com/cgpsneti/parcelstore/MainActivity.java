package com.cgpsneti.parcelstore;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root, content, bar;
    private final String PREF="parcel_store_local";
    private JSONArray products, orders;
    private boolean admin=false;
    private int green=0xFFB7F34A, dark=0xFF101827, card=0xFF1B293B, white=0xFFF4F7FB, muted=0xFFB4C0D0;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(dark); getWindow().setNavigationBarColor(dark);
        load(); render();
    }
    private void load() {
        try {
            String p=getPreferences(0).getString("products", "[{\"name\":\"Drinking water\",\"price\":20},{\"name\":\"Milk\",\"price\":30},{\"name\":\"Bread\",\"price\":35}]");
            products=new JSONArray(p); orders=new JSONArray(getPreferences(0).getString("orders","[]"));
        } catch(Exception e) { products=new JSONArray(); orders=new JSONArray(); }
    }
    private void save() {
        getPreferences(0).edit().putString("products",products.toString()).putString("orders",orders.toString()).apply();
    }
    private TextView text(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); t.setPadding(0,6,0,6); return t;
    }
    private LinearLayout column() { LinearLayout l=new LinearLayout(this); l.setOrientation(1); return l; }
    private void button(LinearLayout parent,String label,Runnable action) {
        Button b=new Button(this); b.setText(label); b.setTextColor(dark); b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,8,0,8);
        parent.addView(b,lp); b.setOnClickListener(v->action.run());
    }
    private void field(LinearLayout parent,String hint, java.util.function.Consumer<String> done) {
        EditText e=new EditText(this); e.setHint(hint); e.setTextColor(white); e.setHintTextColor(muted);
        parent.addView(e,new LinearLayout.LayoutParams(-1,-2));
        e.setSingleLine(true); e.setTag(done);
    }
    private String value(LinearLayout parent,int index) {
        EditText e=(EditText)parent.getChildAt(index); return e.getText().toString().trim();
    }
    private void render() {
        root=column(); root.setBackgroundColor(dark); root.setPadding(20,18,20,20);
        ScrollView scroll=new ScrollView(this); content=column(); scroll.addView(content);
        TextView title=text("📦  PARCEL STORE",24,green,true); root.addView(title);
        TextView sub=text("Simple local ordering · No payments · No account",13,muted,false); root.addView(sub);
        bar=new LinearLayout(this); bar.setOrientation(0);
        Button customer=new Button(this); customer.setText("Customer"); customer.setAllCaps(false);
        Button delivery=new Button(this); delivery.setText("Delivery desk"); delivery.setAllCaps(false);
        bar.addView(customer,new LinearLayout.LayoutParams(0,-2,1)); bar.addView(delivery,new LinearLayout.LayoutParams(0,-2,1));
        root.addView(bar); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        customer.setOnClickListener(v->{admin=false;render();}); delivery.setOnClickListener(v->{admin=true;render();});
        if(admin) showAdmin(); else showCustomer();
        setContentView(root);
    }
    private void showCustomer() {
        content.addView(text("Browse the catalogue",22,white,true));
        content.addView(text("Choose items and send an order request.",14,muted,false));
        for(int i=0;i<products.length();i++) try {
            JSONObject p=products.getJSONObject(i); LinearLayout item=column(); item.setPadding(12,8,12,8); item.setBackgroundColor(card);
            item.addView(text(p.optString("name"),18,white,true));
            item.addView(text("₹"+p.optString("price"),15,green,true));
            final JSONObject chosen=p; button(item,"Add to order",()->placeOrder(chosen));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,8,0,8); content.addView(item,lp);
        } catch(Exception ignored) {}
        if(products.length()==0) content.addView(text("No items yet. Add items in Delivery desk.",15,muted,false));
        content.addView(text("Your requests",20,white,true));
        for(int i=orders.length()-1;i>=0;i--) try {
            JSONObject o=orders.getJSONObject(i);
            content.addView(text(o.optString("item")+" · "+o.optString("status"),15,muted,false));
        } catch(Exception ignored) {}
    }
    private void placeOrder(JSONObject product) {
        LinearLayout form=column(); EditText name=new EditText(this), phone=new EditText(this), address=new EditText(this);
        name.setHint("Your name"); phone.setHint("Phone number"); address.setHint("Delivery address");
        form.addView(name); form.addView(phone); form.addView(address);
        new AlertDialog.Builder(this).setTitle("Place order").setView(form)
            .setNegativeButton("Cancel",null).setPositiveButton("Send request",(d,w)->{
                try {
                    if(name.getText().toString().trim().isEmpty()||phone.getText().toString().trim().isEmpty()||address.getText().toString().trim().isEmpty()) { toast("Please fill all details"); return; }
                    JSONObject o=new JSONObject(); o.put("item",product.optString("name")); o.put("price",product.optDouble("price"));
                    o.put("name",name.getText().toString()); o.put("phone",phone.getText().toString());
                    o.put("address",address.getText().toString()); o.put("status","Waiting for approval");
                    orders.put(o); save(); toast("Order saved on this phone"); render();
                } catch(Exception e) { toast("Could not save order"); }
            }).show();
    }
    private void showAdmin() {
        content.addView(text("Delivery desk",22,white,true));
        content.addView(text("Manage orders and catalogue stored on this phone.",14,muted,false));
        button(content,"＋ Add catalogue item",()->addProduct());
        content.addView(text("Incoming orders",20,white,true));
        for(int i=orders.length()-1;i>=0;i--) try {
            final JSONObject o=orders.getJSONObject(i); LinearLayout box=column(); box.setPadding(12,10,12,10); box.setBackgroundColor(card);
            box.addView(text(o.optString("item")+" · ₹"+o.optString("price"),17,white,true));
            box.addView(text(o.optString("name")+" · "+o.optString("phone"),14,muted,false));
            box.addView(text(o.optString("address"),14,muted,false));
            box.addView(text("Status: "+o.optString("status"),14,green,true));
            button(box,"Approve order",()->setStatus(o,"Approved"));
            button(box,"Reject order",()->setStatus(o,"Rejected"));
            button(box,"Mark delivered",()->setStatus(o,"Delivered — awaiting customer review"));
            button(box,"Customer review received · verify",()->setStatus(o,"Verified Delivered"));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,8,0,8); content.addView(box,lp);
        } catch(Exception ignored) {}
        if(orders.length()==0) content.addView(text("No order requests yet.",15,muted,false));
    }
    private void addProduct() {
        LinearLayout form=column(); EditText n=new EditText(this), p=new EditText(this);
        n.setHint("Item name"); p.setHint("Price in rupees"); p.setInputType(2); form.addView(n); form.addView(p);
        new AlertDialog.Builder(this).setTitle("New catalogue item").setView(form).setNegativeButton("Cancel",null)
            .setPositiveButton("Save",(d,w)->{try{
                if(n.getText().toString().trim().isEmpty())return;
                JSONObject x=new JSONObject(); x.put("name",n.getText().toString()); x.put("price",Double.parseDouble(p.getText().toString()));
                products.put(x); save(); render();
            }catch(Exception e){toast("Enter a valid price");}}).show();
    }
    private void setStatus(JSONObject o,String status) { o.remove("status"); try{o.put("status",status);}catch(Exception ignored){} save(); render(); }
    private void toast(String s) { Toast.makeText(this,s,Toast.LENGTH_SHORT).show(); }
}
