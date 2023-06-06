package com.abrarsardarservices.tiny.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.abrarsardarservices.tiny.Adapters.PostAdapter;
import com.abrarsardarservices.tiny.Models.PostModel;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.Open_Gallery_Camera;
import com.abrarsardarservices.tiny.R;
import com.abrarsardarservices.tiny.VerticalSpacingItemDecorator;
import com.abrarsardarservices.tiny.databinding.FragmentVideosBinding;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;

import java.util.ArrayList;
import java.util.List;


public class Videos extends Fragment {
    FragmentVideosBinding binding;
    FirebaseStorage storage;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentVideosBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        storage = FirebaseStorage.getInstance();

        binding.addVideos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), Open_Gallery_Camera.class);
                intent.putExtra("sValue", "video");
                startActivity(intent);
            }
        });

        ArrayList<PostModel> list = new ArrayList<>();//Arrays.asList(Resources.MEDIA_OBJECTS)
//        binding.recyclerviewVideos.setMediaObjects(list);

        PostAdapter adapter = new PostAdapter(list, initGlide());
//        binding.recyclerviewVideos.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        //binding.recyclerviewVideos.setLayoutManager(layoutManager);
        VerticalSpacingItemDecorator itemDecorator = new VerticalSpacingItemDecorator(10);
       // binding.recyclerviewVideos.addItemDecoration(itemDecorator);


        FirebaseFirestore.getInstance().collection("Users").document(FirebaseAuth.getInstance().getUid())
                .collection("CheckCondition").addSnapshotListener(new EventListener<QuerySnapshot>() { //.whereEqualTo("showrequestedusers", true)
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                list.clear();
                for (DocumentChange dc : value.getDocumentChanges()) {
                    if (dc.getDocument().get("showrequestedusers").equals(true)) {
                        Log.d("Hello1 ", "Hello1");
                        FirebaseFirestore.getInstance().collection("Users")
                                .document(FirebaseAuth.getInstance().getUid()).collection("ShowRequestedUsers")
                                .document(FirebaseAuth.getInstance().getUid()).collection("U").addSnapshotListener(new EventListener<QuerySnapshot>() {
                            @Override
                            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                                list.clear();
                                for (DocumentChange dc : value.getDocumentChanges()) {
                                    if (dc.getType() == DocumentChange.Type.ADDED) {
//                                PostModel postModel = dc.getDocument().toObject(PostModel.class);
                                        UsersModel usersModel = dc.getDocument().toObject(UsersModel.class);
                                        FirebaseFirestore.getInstance().collection("AllVideos").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                                            @Override
                                            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
//                                                list.clear();
                                                List<DocumentSnapshot> list1 = queryDocumentSnapshots.getDocuments();
                                                for (DocumentSnapshot ds : list1) {
                                                    Log.d("Hello2 ", "Hello2");
                                                    Log.d("dc.getDocument() ", ds.get("userId").toString());
                                                    Log.d("postModel.getUserId() ", usersModel.getUserId());
                                                    PostModel postModel = ds.toObject(PostModel.class);
                                                    if (ds.get("userId").equals(usersModel.getUserId())) {

                                                        FirebaseFirestore.getInstance().collection("ShowedVideos").document(FirebaseAuth.getInstance().getUid())
                                                                .collection("data").document(ds.get("pushvalue").toString()).set(postModel);
                                                    }
                                                }

                                            }
                                        });

                                    }
                                }
                                adapter.notifyDataSetChanged();
                            }
                        });
                    }
                }
            }
        });


//        FirebaseFirestore.getInstance().collection("ShowedVideos").document(FirebaseAuth.getInstance().getUid())
//                .collection("data").addSnapshotListener(new EventListener<QuerySnapshot>() {
//            @Override
//            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
//                for (DocumentChange dc : value.getDocumentChanges()) {
//                    if (dc.getType() == DocumentChange.Type.ADDED) {
//                        PostModel postModel = dc.getDocument().toObject(PostModel.class);
//                        list.add(postModel);
//
//                    }
//                }
//                adapter.notifyDataSetChanged();
//            }
//        });

        FirebaseFirestore.getInstance().collection("ShowedVideos").document(FirebaseAuth.getInstance().getUid())
                .collection("data").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                List<DocumentSnapshot> list1 = queryDocumentSnapshots.getDocuments();
                for (DocumentSnapshot ds : list1) {
                    PostModel postModel = ds.toObject(PostModel.class);
                    list.add(postModel);
                }
                adapter.notifyDataSetChanged();
            }
        });

        return root;
    }

    private RequestManager initGlide() {
        RequestOptions options = new RequestOptions()
                .placeholder(R.color.white)
                .error(R.color.white);

        return Glide.with(this)
                .setDefaultRequestOptions(options);
    }
}