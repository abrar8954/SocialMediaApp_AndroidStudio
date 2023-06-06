package com.abrarsardarservices.tiny.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.abrarsardarservices.tiny.Models.PostModel;
import com.abrarsardarservices.tiny.R;
import com.abrarsardarservices.tiny.VideoPlayerViewHolder;
import com.bumptech.glide.RequestManager;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class PostAdapter extends RecyclerView.Adapter {  //PostAdapter.viewholder //<RecyclerView.ViewHolder>

    //ArrayList<PostModel> list;
    // Context context;
    ArrayList<PostModel> mediaObjects; //PostModel
    private RequestManager requestManager;
    int IMAGE_VIEW_TYPE = 1, VIDEO_VIEW_TYPE = 2;

    public PostAdapter(ArrayList<PostModel> mediaObjects, RequestManager requestManager) {//PostModel
        this.mediaObjects = mediaObjects;
        this.requestManager = requestManager;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        if (viewType == IMAGE_VIEW_TYPE) {
            View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.samplepost, viewGroup, false);
            return new imageviewholder(view);
        } else {
            return new VideoPlayerViewHolder(
                    LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sampleviseo, viewGroup, false));

        }
    }

    @Override
    public int getItemViewType(int position) {
//        Log.d("rrrrrrrr4", "rrrrrrrr4 " + drecieveId);
//        Log.d("valll", "valll " + messageModels.get(position).getuId());

        if (mediaObjects.get(position).getTitle().equals("image")) {
            return IMAGE_VIEW_TYPE;//=1
        } else {
            return VIDEO_VIEW_TYPE;//=2
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        PostModel postModel = mediaObjects.get(position);
        if (viewHolder.getClass() == imageviewholder.class) {
            Picasso.get().load(postModel.getPost()).placeholder(R.drawable.user).into(((imageviewholder) viewHolder).img_post);
              ((imageviewholder) viewHolder).name_post.setText(postModel.getUsrName());
            Picasso.get().load(postModel.getProfilepic()).placeholder(R.drawable.user).into(((imageviewholder) viewHolder).pro_img_post);
        } else {
            ((VideoPlayerViewHolder) viewHolder).onBind(mediaObjects.get(position), requestManager);
        }
    }

    @Override
    public int getItemCount() {
        return mediaObjects.size();
    }

    public class imageviewholder extends RecyclerView.ViewHolder {
        ImageView img_post, pro_img_post;
        TextView name_post;

        public imageviewholder(@NonNull @NotNull View itemView) {
            super(itemView);

            img_post = itemView.findViewById(R.id.ivPost);
            pro_img_post = itemView.findViewById(R.id.proImgPost);
            name_post = itemView.findViewById(R.id.namePost);

        }
    }
    

//    public PostAdapter(ArrayList<PostModel> list, Context context) {
//        this.list = list;
//        this.context = context;
//    }
//
//    @NonNull
//    @NotNull
//    @Override
//    public viewholder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(context).inflate(R.layout.sampleviseo, parent, false);
//        return new viewholder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull @NotNull viewholder holder, int position) {
//        PostModel postModel = list.get(position);
//        Picasso.get().load(postModel.getPost()).placeholder(R.drawable.user).into(holder.img_post);
////        holder.img_post.setImageURI(postModel.getPosts());
//    }
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    public class viewholder extends RecyclerView.ViewHolder {
//        ImageView img_post;
//        public viewholder(@NonNull @NotNull View itemView) {
//            super(itemView);
//
//            img_post = itemView.findViewById(R.id.ivPost);
//
//        }
//    }
}
