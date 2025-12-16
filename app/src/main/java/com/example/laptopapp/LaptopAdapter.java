package com.example.laptopapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LaptopAdapter extends RecyclerView.Adapter<LaptopAdapter.LaptopViewHolder> {

    private Context context;
    private List<Laptop> laptopList;
    private DatabaseHelper dbHelper;

    public LaptopAdapter(Context context, List<Laptop> laptopList) {
        this.context = context;
        this.laptopList = laptopList;
        this.dbHelper = new DatabaseHelper(context);
    }

    public void updateList(List<Laptop> newList) {
        this.laptopList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LaptopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_laptop, parent, false);
        return new LaptopViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LaptopViewHolder holder, int position) {
        Laptop laptop = laptopList.get(position);
        holder.tvName.setText(laptop.getName());
        holder.tvScreenSize.setText(laptop.getScreenSize());
        holder.tvWeight.setText(String.valueOf(laptop.getWeight()) + " kg");

        holder.itemView.setOnClickListener(v -> {
            // Open details or edit (Requirement says click to show details, Edit via 'more'
            // button)
            // For now, let's just make click also open Edit for simplicity, or strictly
            // follow requirements?
            // "bấm vào 1 item nó hiện thông tin chi tiết" -> Maybe a dialog or just open
            // AddEditActivity in view-only mode?
            // "More button -> Edit/Delete"
            // Let's implement More button actions clearly.
            // For item click, I will open AddEditActivity in EDIT mode effectively showing
            // details.
            Intent intent = new Intent(context, AddEditActivity.class);
            intent.putExtra("LAPTOP_ID", laptop.getId()); // Pass ID to load details
            context.startActivity(intent);
        });

        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, holder.btnMore);
            popup.getMenu().add("Sửa");
            popup.getMenu().add("Xóa");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Sửa")) {
                    Intent intent = new Intent(context, AddEditActivity.class);
                    intent.putExtra("LAPTOP_ID", laptop.getId());
                    context.startActivity(intent);
                } else if (item.getTitle().equals("Xóa")) {
                    dbHelper.deleteLaptop(laptop.getId());
                    laptopList.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, laptopList.size());
                    Toast.makeText(context, "Đã xóa laptop", Toast.LENGTH_SHORT).show();
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return laptopList.size();
    }

    public static class LaptopViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvScreenSize, tvWeight;
        ImageButton btnMore;

        public LaptopViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvScreenSize = itemView.findViewById(R.id.tvScreenSize);
            tvWeight = itemView.findViewById(R.id.tvWeight);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}
