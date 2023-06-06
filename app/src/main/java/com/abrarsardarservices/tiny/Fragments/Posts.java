package com.abrarsardarservices.tiny.Fragments;

import static android.content.Context.MODE_PRIVATE;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.abrarsardarservices.tiny.Adapters.PostAdapter;
import com.abrarsardarservices.tiny.Models.PostModel;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.Open_Gallery_Camera;
import com.abrarsardarservices.tiny.R;
import com.abrarsardarservices.tiny.RecieverActivity;
import com.abrarsardarservices.tiny.VerticalSpacingItemDecorator;
import com.abrarsardarservices.tiny.databinding.FragmentPostsBinding;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

//import com.theartofdev.edmodo.cropper.CropImage;
//import com.theartofdev.edmodo.cropper.CropImageView;


public class Posts extends Fragment {
    FragmentPostsBinding binding;
    FirebaseStorage storage;
    String[] permissions = new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO};
    private int requestCode = 1;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentPostsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        storage = FirebaseStorage.getInstance();

        binding.addPosts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), Open_Gallery_Camera.class);
//                intent.putExtra("sValue", "post");
                startActivity(intent);

            }
        });

        ArrayList<PostModel> list = new ArrayList<>();//Arrays.asList(Resources.MEDIA_OBJECTS)//PostModel
      //  binding.recyclerviewPosts.setMediaObjects(list);

        PostAdapter adapter = new PostAdapter(list, initGlide());
    //    binding.recyclerviewPosts.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
     //   binding.recyclerviewPosts.setLayoutManager(layoutManager);
        VerticalSpacingItemDecorator itemDecorator = new VerticalSpacingItemDecorator(10);
      //  binding.recyclerviewPosts.addItemDecoration(itemDecorator);

//        FirebaseDatabase.getInstance().getReference().child("Posts").child(FirebaseAuth.getInstance().getUid())
//                .addValueEventListener(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                            PostModel postModel = dataSnapshot.getValue(PostModel.class);
////                            postModel.setPost(dataSnapshot.child("post").getValue().toString());
//                            list.add(postModel);
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//                    }
//                });

//        FirebaseFirestore.getInstance().collection("Users")
//                .document(FirebaseAuth.getInstance().getUid()).collection("ShowRequestedUsers")
//                .document(FirebaseAuth.getInstance().getUid()).collection("U").addSnapshotListener(new EventListener<QuerySnapshot>() {
//            @Override
//            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
//                for (DocumentChange dc : value.getDocumentChanges()) {
//                    if (dc.getType() == DocumentChange.Type.ADDED) {
//                        PostModel postModel = dc.getDocument().toObject(PostModel.class);
//                        FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
//                                .collection("data").addSnapshotListener(new EventListener<QuerySnapshot>() {
//                            @Override
//                            public void onEvent(@Nullable  QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
//                                for (DocumentChange dc : value.getDocumentChanges()) {
//                                    Log.d("dc.getDocument() ",dc.getDocument().get("userId").toString());
//                                    Log.d("postModel.getUserId() ",postModel.getUserId());
//                                    if(dc.getDocument().get("userId").equals(postModel.getUserId())){
//                                       String s = "select"; //FirebaseAuth.getInstance().getUid()
//                                       HashMap<String, Object> obj = new HashMap<>();
//                                       obj.put("userId", s);
//                                       FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
//                                               .collection("data").document(dc.getDocument().get("pushvalue").toString()).update(obj);
//                                   }
//                                }
//                                adapter.notifyDataSetChanged();
//                            }
//                        });
//
//                    }
//                }
//                adapter.notifyDataSetChanged();
//            }
//        });

//        FirebaseFirestore.getInstance().collection("Posts")
//                .document(FirebaseAuth.getInstance().getUid()).collection("postdata").addSnapshotListener(new EventListener<QuerySnapshot>() {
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

        final boolean[] check = {true};
        SharedPreferences getshrd = getContext().getSharedPreferences("UserId_ChatActivity", MODE_PRIVATE);
        String value = getshrd.getString("usrId", "show");
        Log.d("whatis", "whatis " + value);
        //&& dataSnapshot.child("usrIdR").getValue().toString().equals(FirebaseAuth.getInstance().getUid())    ---> es code
        // ki zaroorat nahi ha jab jo call kar raha ha tou reciever wali activity automatically us post activity ma nahi
        // chala gi kyun ka value ma bhi login(auth) user wali  hi id hogi
        Log.d("check[0]1", "check[0]1 " + check[0]);
//        Log.d("usersModel.getUserIdS()", "usersModel.getUserIdS() " + usersModel.getUserIdS());
       FirebaseDatabase.getInstance().getReference().child("users")
                .orderByChild("status")
                .equalTo(0).limitToFirst(1).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NotNull DataSnapshot snapshot) {
                if(snapshot.getChildrenCount() > 0) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                       // Toast.makeText(getContext(), "calling..", Toast.LENGTH_SHORT).show();
                        Log.d("whatis1", "whatis1 " + dataSnapshot.child("status").getValue().toString());
                        Log.d("check[0]2", "check[0]2 " + check[0]);
                        // yeh check[0] wali condition es liya lagayi ha taka jab hum reciever activity se call activity ki taraf
                        // ja raha tha tou callactivity ma database update horaha tha us ka update hona ki wajah se yeh wala
                        // addvalueeventlistener apnaap chal raha tha es se callactivity ma jana kaliya duble click karna
                        // parta tha 'ivCallPIckup' par aur ye same path ka liya ha agr jo update horaha ha aur jo activity ma ha
                        // aur chal raha ha wo same hain tab chala ga
                        if (check[0] == true) {
//                        if (dataSnapshot.child("status").getValue().toString().equals("1") && dataSnapshot.child("usrIdR").getValue().toString()
//                                .equals(FirebaseAuth.getInstance().getUid())) {
                            check[0] = false;

                        if (isPermissionsGranted()) {
                            Toast.makeText(getContext(), "permissiongranted..", Toast.LENGTH_SHORT).show();
                            Toast.makeText(getContext(), "calling..", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(getContext(), RecieverActivity.class);
                            startActivity(intent);

                        } else {
                            Toast.makeText(getContext(), "permissionask", Toast.LENGTH_SHORT).show();
                            askPermissions();
                        }




//                        }
                        }
                    }
                }


            }

            @Override
            public void onCancelled(@androidx.annotation.NonNull @NotNull DatabaseError error) {

            }
        });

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
                                        FirebaseFirestore.getInstance().collection("AllPosts").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                                            @Override
                                            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
//                                                list.clear();
                                                List<DocumentSnapshot> list1 = queryDocumentSnapshots.getDocuments();
                                                for (DocumentSnapshot ds : list1) {
                                                    Log.d("Hello2 ", "Hello2");
                                                    Log.d("dc.getDocument() ", ds.get("userId").toString());
                                                    Log.d("postModel.getUserId() ", usersModel.getUserId());
                                                    PostModel postModel = ds.toObject(PostModel.class);
//                                                    postModel.setProfilepic(usersModel.getProfilepic());
                                                    if (ds.get("userId").equals(usersModel.getUserId())) {

                                                        FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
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


//        .addSnapshotListener(new EventListener<QuerySnapshot>() {
//            @Override
//            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
//                list.clear();
//                for (DocumentChange dc : value.getDocumentChanges()) {
//                    Log.d("Hello2 ", "Hello2");
//                    Log.d("dc.getDocument() ", dc.getDocument().get("userId").toString());
//                    Log.d("postModel.getUserId() ", usersModel.getUserId());
//                    PostModel postModel = dc.getDocument().toObject(PostModel.class);
//                    if (dc.getDocument().get("userId").equals(usersModel.getUserId())) {
//
//                        FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
//                                .collection("data").document(dc.getDocument().get("pushvalue").toString()).set(postModel);
//                    }
//                }
//                adapter.notifyDataSetChanged();
//            }
//        });

        FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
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

//        FirebaseFirestore.getInstance().collection("ShowedPosts").document(FirebaseAuth.getInstance().getUid())
//                .collection("data").addSnapshotListener(new EventListener<QuerySnapshot>() { //FirebaseAuth.getInstance().getUid()
//            @Override
//            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
////                list.clear();
//                for (DocumentChange dc : value.getDocumentChanges()) {
//                    if (dc.getType() == DocumentChange.Type.ADDED) {
//                        PostModel postModel = dc.getDocument().toObject(PostModel.class);
//                        list.add(postModel);
//                    }
//                }
//                adapter.notifyDataSetChanged();
//            }
//        });

        return root;
    }


    void askPermissions() {
        ActivityCompat.requestPermissions(getActivity(), permissions, requestCode);
    }

    private boolean isPermissionsGranted() {
        for (String permission : permissions) {
            if (ActivityCompat.checkSelfPermission(getContext(), permission) != PackageManager.PERMISSION_GRANTED)
                return false;
        }

        return true;
    }


    private RequestManager initGlide() {
        RequestOptions options = new RequestOptions()
                .placeholder(R.color.white)
                .error(R.color.white);

        return Glide.with(this)
                .setDefaultRequestOptions(options);
    }


//    @Override
//    public void onDestroy() {
//        if(binding.recyclerviewPosts!=null)
//            binding.recyclerviewPosts.releasePlayer();
//        super.onDestroy();
//    }
}