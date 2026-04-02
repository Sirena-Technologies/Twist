package com.example.pathfindingsimulator;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;

public class Home extends AppCompatActivity {
    String ip;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_home);
        this.ip = getIntent().getStringExtra("ip_add");
        ((Button) findViewById(R.id.sparseButton)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                System.gc();
                Home.this.startActivity(new Intent(Home.this, SparseActivity.class));
            }
        });
        ((Button) findViewById(R.id.gridButton)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                System.gc();
                Intent gridActivity = new Intent(Home.this, GridActivity.class);
                gridActivity.putExtra("ip_add1", Home.this.ip);
                Home.this.startActivity(gridActivity);
            }
        });
        ((Button) findViewById(R.id.recordPlayButton)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                System.gc();
                Intent rec = new Intent(Home.this, RecordAndPlay.class);
                rec.putExtra("ip_add", Home.this.ip);
                Home.this.startActivity(rec);
            }
        });
    }
}
