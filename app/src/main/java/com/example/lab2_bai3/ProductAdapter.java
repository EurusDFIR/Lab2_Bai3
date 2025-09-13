package com.example.lab2_bai3;

// ProductAdapter.java
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab2_bai3.model.Laptop;
import com.example.lab2_bai3.model.Phone;
import com.example.lab2_bai3.model.Product;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH> {
    private final ArrayList<Product> data = new ArrayList<>();
    private final NumberFormat currency = NumberFormat.getInstance(new Locale("vi","VN"));

    public void add(Product p) {
        data.add(p);
        notifyItemInserted(data.size() - 1);
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Product p = data.get(position);
        String name = p.getTypeLabel() + " - " + p.getName();
        String info = "Mã: " + p.getId() + " • Giá gốc: " + currency.format(p.getBasePrice()) + " đ";

        if (p instanceof Laptop) {
            int m = ((Laptop) p).getSoThangBaoHanh();
            info += " • BH: " + m + " tháng";
        } else if (p instanceof Phone) {
            info += " • VAT 10%";
        }

        String price = "Giá bán: " + currency.format(p.getSalePrice()) + " đ";

        h.tvName.setText(name);
        h.tvInfo.setText(info);
        h.tvPrice.setText(price);
    }

    @Override
    public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvInfo, tvPrice;
        VH(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvInfo = v.findViewById(R.id.tvInfo);
            tvPrice = v.findViewById(R.id.tvPrice);
        }
    }
}
