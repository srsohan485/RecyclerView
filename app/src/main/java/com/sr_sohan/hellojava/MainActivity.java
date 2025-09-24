package com.sr_sohan.hellojava;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    HashMap<String,String>hashMap;
    ArrayList<HashMap<String,String >>arrayList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        recyclerView=findViewById(R.id.recyclerView);

        arrayList=new ArrayList<>();

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);


        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);


        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);


        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("video_id","-8SlOkUAW-4");
        hashMap.put("title","Tune Maari Entriyaan Song ");
        arrayList.add(hashMap);


        MyAdapter myAdapter=new MyAdapter();
        recyclerView.setAdapter(myAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.myViewHolder>{

        private class myViewHolder extends RecyclerView.ViewHolder{

            ImageView imageView;
            TextView textView;

            public myViewHolder(@NonNull View itemView) {
                super(itemView);
                imageView=itemView.findViewById(R.id.imageView);
                textView=itemView.findViewById(R.id.textView);

            }
        }

        @NonNull
        @Override
        public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater=getLayoutInflater();
            View myView=inflater.inflate(R.layout.recycle_item,parent,false);
            return new myViewHolder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewHolder holder, int position) {

            hashMap=arrayList.get(position);

            String video_id=hashMap.get("video_id");
            String title=hashMap.get("title");
            String imgurl="https://img.youtube.com/vi/"+video_id+"/0.jpg";
            holder.textView.setText(title);
            Picasso.get()
                    .load(imgurl)
                    .placeholder(R.drawable.ic_android_black_24dp)
                    .into(holder.imageView);





        }

        @Override
        public int getItemCount() {
            return arrayList.size();
        }


    }
}
