package com.example.buddyapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.buddyapp.R;
import com.example.buddyapp.models.Friend;

import java.util.ArrayList;
import java.util.List;

public class FriendAdapter extends RecyclerView.Adapter<FriendAdapter.FriendViewHolder> {
    
    private Context context;
    private List<Friend> friendList;
    private List<Friend> friendListFull; // For search functionality
    private OnItemClickListener listener;
    
    public interface OnItemClickListener {
        void onItemClick(Friend friend);
        void onWhatsAppClick(Friend friend);
        void onDeleteClick(Friend friend);
    }
    
    public FriendAdapter(Context context, List<Friend> friendList) {
        this.context = context;
        this.friendList = friendList;
        this.friendListFull = new ArrayList<>(friendList);
    }
    
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public FriendViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_friend, parent, false);
        return new FriendViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull FriendViewHolder holder, int position) {
        Friend friend = friendList.get(position);
        
        holder.tvName.setText(friend.getName());
        holder.tvPhone.setText(friend.getPhone());
        
        // Set gender icon
        if ("Male".equalsIgnoreCase(friend.getGender())) {
            holder.ivGender.setImageResource(R.drawable.ic_male);
        } else {
            holder.ivGender.setImageResource(R.drawable.ic_female);
        }
        
        // Show birthday indicator if today is birthday
        if (friend.isBirthdayToday()) {
            holder.ivBirthday.setVisibility(View.VISIBLE);
            holder.btnWhatsApp.setVisibility(View.VISIBLE);
        } else {
            holder.ivBirthday.setVisibility(View.GONE);
            holder.btnWhatsApp.setVisibility(View.GONE);
        }
        
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(friend);
            }
        });
        
        holder.btnWhatsApp.setOnClickListener(v -> {
            if (listener != null) {
                listener.onWhatsAppClick(friend);
            }
        });
        
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(friend);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return friendList.size();
    }
    
    public void updateList(List<Friend> newList) {
        friendList.clear();
        friendList.addAll(newList);
        friendListFull = new ArrayList<>(newList);
        notifyDataSetChanged();
    }
    
    public void filter(String query) {
        friendList.clear();
        if (query.isEmpty()) {
            friendList.addAll(friendListFull);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            for (Friend friend : friendListFull) {
                if (friend.getName().toLowerCase().contains(lowerCaseQuery) ||
                    friend.getPhone().toLowerCase().contains(lowerCaseQuery) ||
                    (friend.getEmail() != null && friend.getEmail().toLowerCase().contains(lowerCaseQuery))) {
                    friendList.add(friend);
                }
            }
        }
        notifyDataSetChanged();
    }
    
    static class FriendViewHolder extends RecyclerView.ViewHolder {
        ImageView ivGender, ivBirthday;
        TextView tvName, tvPhone;
        ImageButton btnWhatsApp, btnDelete;
        
        public FriendViewHolder(@NonNull View itemView) {
            super(itemView);
            ivGender = itemView.findViewById(R.id.ivGender);
            ivBirthday = itemView.findViewById(R.id.ivBirthday);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            btnWhatsApp = itemView.findViewById(R.id.btnWhatsApp);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
