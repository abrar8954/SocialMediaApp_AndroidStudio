package com.abrarsardarservices.tiny;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.abrarsardarservices.tiny.databinding.ActivityCallBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;


public class CallActivity extends AppCompatActivity {

    //old code
    //    ActivityCallBinding binding;
//
//    //  FirebaseAuth auth;
//    String username = "";
//    String friendsUsername = "";
//
//    boolean isPeerConnected = false;
//
//    DatabaseReference firebaseRef;
//
//    boolean isAudio = true;
//    boolean isVideo = true;
//    //  String createdBy;
//
//    //  boolean pageExit = false;
//
//    //  String recieveId;
//    //  String senderId;




    //new code
    ActivityCallBinding binding;
    String uniqueId = "";
    FirebaseAuth auth;
    String username = "";
    String friendsUsername = "";

    boolean isPeerConnected = false;

    DatabaseReference firebaseRef;

    boolean isAudio = true;
    boolean isVideo = true;
    String createdBy;

    boolean pageExit = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCallBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        //old code
        //        //auth = FirebaseAuth.getInstance();
//        firebaseRef = FirebaseDatabase.getInstance().getReference().child("users");
//
//
////        recieveId = getIntent().getStringExtra("recieveIdSeAc");
////        senderId = getIntent().getStringExtra("senderIdSeAc");
//
//
////        username = getIntent().getStringExtra("username");
//        username = getIntent().getStringExtra("username1");
//        friendsUsername = getIntent().getStringExtra("friendsUsername");
//        if (username != null) {
//            sendCallRequest();
//        }
//
////        binding.callBtn.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) {
////                friendsUsername = binding.friendNameEdit.getText().toString();
////                sendCallRequest();
////            }
////        });
////        String incoming = getIntent().getStringExtra("incoming");
////        createdBy = getIntent().getStringExtra("createdBy");
//
//
////        friendsUsername = incoming;
//        //friendsUsername = recieveId;
//
//
//        binding.toggleAudioBtn.setOnClickListener(new View.OnClickListener() { //micBtn
//            @Override
//            public void onClick(View view) {
//                isAudio = !isAudio;
//                callJavaScriptFunction("javascript:toggleAudio(\"" + isAudio + "\")");
//                if (isAudio) {
//                    binding.toggleAudioBtn.setImageResource(R.drawable.ic_baseline_mic_32);
//                } else {
//                    binding.toggleAudioBtn.setImageResource(R.drawable.ic_baseline_mic_off_32);
//                }
//            }
//        });
//
//        binding.toggleVideoBtn.setOnClickListener(new View.OnClickListener() {  //videoBtn
//            @Override
//            public void onClick(View view) {
//                isVideo = !isVideo;
//                callJavaScriptFunction("javascript:toggleVideo(\"" + isVideo + "\")");
//                if (isVideo) {
//                    binding.toggleVideoBtn.setImageResource(R.drawable.ic_volume_up_grey_24dp);
//                } else {
//                    binding.toggleVideoBtn.setImageResource(R.drawable.ic_volume_up_grey_24dp);
//                }
//            }
//        });
//        setupWebView();
//
////        binding.endCall.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) {
////                finish();
////            }
////        });




        //new code
        auth = FirebaseAuth.getInstance();
        firebaseRef = FirebaseDatabase.getInstance().getReference().child("users");

        username = getIntent().getStringExtra("username");
        String incoming = getIntent().getStringExtra("incoming");
        createdBy = getIntent().getStringExtra("createdBy");

//        friendsUsername = "";
//
//        if(incoming.equalsIgnoreCase(friendsUsername))
//            friendsUsername = incoming;

        friendsUsername = incoming;

        setupWebView();

        binding.micBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isAudio = !isAudio;
                callJavaScriptFunction("javascript:toggleAudio(\""+isAudio+"\")");
                if(isAudio){
                    binding.micBtn.setImageResource(R.drawable.btn_unmute_normal);
                } else {
                    binding.micBtn.setImageResource(R.drawable.btn_mute_normal);
                }
            }
        });

        binding.videoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isVideo = !isVideo;
                callJavaScriptFunction("javascript:toggleVideo(\""+isVideo+"\")");
                if(isVideo){
                    binding.videoBtn.setImageResource(R.drawable.btn_video_normal);
                } else {
                    binding.videoBtn.setImageResource(R.drawable.btn_video_muted);
                }
            }
        });

        binding.endCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }



    //old code

//    void sendCallRequest() {
//        if (!isPeerConnected) {
//            Toast.makeText(this, "You are not connected. Please check your internet.", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        firebaseRef.child(friendsUsername).child("incoming").setValue(username);
//        firebaseRef.child(friendsUsername).child("isAvailable").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                if (snapshot.getValue().toString() == "true") {
//                    listenConnId();
//                }
//
//            }
//
//            @Override
//            public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//            }
//        });
//    }
//
//    void listenConnId() {
//
//        firebaseRef.child(friendsUsername).child("connId").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                if (snapshot.getValue() == null)
//                    return;
//
////                binding.inputLayout.setVisibility(View.GONE);  //loadinggroup
//                binding.callControlLayout.setVisibility(View.VISIBLE); //controls
//                String connId = snapshot.getValue(String.class);
//                callJavaScriptFunction("javascript:startCall(\"" + connId + "\")");
//            }
//
//            @Override
//            public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//            }
//        });
//    }
//
//
//    void setupWebView() {
//        binding.webView.setWebChromeClient(new WebChromeClient() {
//            @Override
//            public void onPermissionRequest(PermissionRequest request) {
//
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    request.grant(request.getResources());
//                }
//            }
//        });
//
//        binding.webView.getSettings().setJavaScriptEnabled(true);
//        binding.webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
//        binding.webView.addJavascriptInterface(new InterfaceJava(this), "Android");
//
//        loadVideoCall();
//    }
//
//    public void loadVideoCall() {
//        String filePath = "file:android_asset/call.html";
//        binding.webView.loadUrl(filePath);
//
//        binding.webView.setWebViewClient(new WebViewClient() {
//            @Override
//            public void onPageFinished(WebView view, String url) {
//                initializePeer();
//            }
//        });
//    }
//
//    String uniqueId = "";
//
//    void initializePeer() {
//        uniqueId = getUniqueId();
//
//        callJavaScriptFunction("javascript:init(\"" + uniqueId + "\")");
//        firebaseRef.child(username).child("incoming").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                onCallRequest(snapshot.getValue().toString());
//            }
//
//            @Override
//            public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//            }
//        });
//
////        if (senderId.equalsIgnoreCase(FirebaseAuth.getInstance().getUid())) {
////            if (pageExit)
////                return;
////            firebaseRef.child(username).child("connId").setValue(uniqueId);
////            firebaseRef.child(username).child("isAvailable").setValue(true);
//
////            binding.loadingGroup.setVisibility(View.GONE);
////            binding.controls.setVisibility(View.VISIBLE);
//
////            FirebaseDatabase.getInstance().getReference()
////                    .child("profiles")
////                    .child(friendsUsername)
////                    .addListenerForSingleValueEvent(new ValueEventListener() {
////                        @Override
////                        public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                            User user = snapshot.getValue(User.class);
////
////                            Glide.with(CallActivity.this).load(user.getProfile())
////                                    .into(binding.profile);
////                            binding.name.setText(user.getName());
////                            binding.city.setText(user.getCity());
////
////                        }
////
////                        @Override
////                        public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                        }
////                    });
////
////        } else {
////            new Handler().postDelayed(new Runnable() {
////                @Override
////                public void run() {
////                    friendsUsername = senderId;
////                    FirebaseDatabase.getInstance().getReference()
////                            .child("profiles")
////                            .child(friendsUsername)
////                            .addListenerForSingleValueEvent(new ValueEventListener() {
////                                @Override
////                                public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                                    User user = snapshot.getValue(User.class);
////
////                                    Glide.with(CallActivity.this).load(user.getProfile())
////                                            .into(binding.profile);
////                                    binding.name.setText(user.getName());
////                                    binding.city.setText(user.getCity());
////
////                                }
////
////                                @Override
////                                public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                                }
////                            });
////                    FirebaseDatabase.getInstance().getReference()
////                            .child("users")
////                            .child(friendsUsername)
////                            .child("connId")
////                            .addListenerForSingleValueEvent(new ValueEventListener() {
////                                @Override
////                                public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                                    if (snapshot.getValue() != null) {
////                    sendCallRequest();
////                                    }
////                                }
////
////                                @Override
////                                public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                                }
//////                            });
////                }
////            }, 3000);
////        }
//
//    }
//
//    private void onCallRequest(String caller) {
//        if (caller == null)
//            return;
//
////        binding.acceptBtn.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) {
////                firebaseRef.child(username).child("connId").setValue(uniqueId);
////                firebaseRef.child(username).child("isAvailable").setValue(true);
////
////                binding.callLayout.setVisibility(View.GONE);
////                //  binding.inputLayout.setVisibility(View.GONE);  //loadinggroup
////                binding.callControlLayout.setVisibility(View.VISIBLE); //controls
////            }
////        });
////
////        binding.rejectBtn.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) {
////                firebaseRef.child(username).child("incoming").setValue(null);
////                binding.callLayout.setVisibility(View.GONE);
////            }
////        });
//    }
//
//    String getUniqueId() {
//        return UUID.randomUUID().toString();
//    }
//
//    void callJavaScriptFunction(String s) {
//        binding.webView.post(new Runnable() {
//            @Override
//            public void run() {
//                binding.webView.evaluateJavascript(s, null);
//            }
//        });
//    }
//
//    public void onPeerConnected() {
//        isPeerConnected = true;
//    }
//
//
////        (String function;){
////            binding.webView.post(new Runnable() {
////                @Override
////                public void run() {
////                    binding.webView.evaluateJavascript(function, null);
////                }
////            });
////        }
//
//
//    @Override
//    public void onBackPressed() {
//        finish();
//    }
//
//    @Override
//    protected void onDestroy() {
//        firebaseRef.child(username).setValue(null);
//        binding.webView.loadUrl("about:blank");
//        super.onDestroy();
//    }








    //new code
    void setupWebView() {
        binding.webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(PermissionRequest request) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    request.grant(request.getResources());
                }
            }
        });

        binding.webView.getSettings().setJavaScriptEnabled(true);
        binding.webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        binding.webView.addJavascriptInterface(new InterfaceJava(this), "Android");

        loadVideoCall();
    }

    public void loadVideoCall() {
        String filePath = "file:android_asset/call.html";
        binding.webView.loadUrl(filePath);

        binding.webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                initializePeer();
            }
        });
    }


    void initializePeer() {
        uniqueId = getUniqueId();

        callJavaScriptFunction("javascript:init(\"" + uniqueId + "\")");

        if(createdBy.equalsIgnoreCase(username)) {
            if(pageExit)
                return;
            firebaseRef.child(username).child("connId").setValue(uniqueId);
            firebaseRef.child(username).child("isAvailable").setValue(true);

            binding.loadingGroup.setVisibility(View.GONE);
            binding.controls.setVisibility(View.VISIBLE);



        } else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    friendsUsername = createdBy;

                    FirebaseDatabase.getInstance().getReference()
                            .child("users")
                            .child(friendsUsername)
                            .child("connId")
                            .addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                                    if(snapshot.getValue() != null) {
                                        sendCallRequest();
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull @NotNull DatabaseError error) {

                                }
                            });
                }
            }, 3000);
        }

    }

    public void onPeerConnected(){
        isPeerConnected = true;
    }

    void sendCallRequest(){
        if(!isPeerConnected) {
            Toast.makeText(this, "You are not connected. Please check your internet.", Toast.LENGTH_SHORT).show();
            return;
        }

        listenConnId();
    }

    void listenConnId() {
        firebaseRef.child(friendsUsername).child("connId").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                if(snapshot.getValue() == null)
                    return;

                binding.loadingGroup.setVisibility(View.GONE);
                binding.controls.setVisibility(View.VISIBLE);
                String connId = snapshot.getValue(String.class);
                callJavaScriptFunction("javascript:startCall(\""+connId+"\")");
            }

            @Override
            public void onCancelled(@NonNull @NotNull DatabaseError error) {

            }
        });
    }

    void callJavaScriptFunction(String function){
        binding.webView.post(new Runnable() {
            @Override
            public void run() {
                binding.webView.evaluateJavascript(function, null);
            }
        });
    }

    String getUniqueId(){
        return UUID.randomUUID().toString();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pageExit = true;
        firebaseRef.child(createdBy).setValue(null);
        finish();
    }

}