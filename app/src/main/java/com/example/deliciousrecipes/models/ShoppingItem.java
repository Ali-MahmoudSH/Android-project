package com.example.deliciousrecipes.models;

public class ShoppingItem {
    private final long id;
    private final String itemName;
    private boolean checked;

    public ShoppingItem(long id, String itemName, boolean checked) {
        this.id = id;
        this.itemName = itemName;
        this.checked = checked;
    }

    public long getId() { return id; }
    public String getItemName() { return itemName; }
    public boolean isChecked() { return checked; }
    public void setChecked(boolean checked) { this.checked = checked; }
}
