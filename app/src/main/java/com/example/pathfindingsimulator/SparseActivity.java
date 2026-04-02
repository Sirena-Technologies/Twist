package com.example.pathfindingsimulator;

import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.core.view.MenuCompat;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class SparseActivity extends FragmentActivity {
    SparseView sparse;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sparse);
        final TextView rezultate = (TextView) findViewById(R.id.rezultate);
        final TextView weightEdge = (TextView) findViewById(R.id.weightEdge);
        this.sparse = (SparseView) findViewById(R.id.sparse);
        ((Button) findViewById(R.id.start)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SparseActivity.this.sparse.buttonClicked = 1;
            }
        });
        ((Button) findViewById(R.id.stop)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SparseActivity.this.sparse.buttonClicked = 2;
            }
        });
        ((Button) findViewById(R.id.vertex)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SparseActivity.this.sparse.buttonClicked = 3;
            }
        });
        ((Button) findViewById(R.id.edge)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SparseActivity.this.sparse.buttonClicked = 4;
            }
        });
        weightEdge.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() != 0 || keyCode != 66 || SparseActivity.this.sparse.edgeReady != 1) {
                    return false;
                }
                SparseActivity.this.sparse.graph.addEdge(SparseActivity.this.sparse.edgeStart, SparseActivity.this.sparse.edgeStop, (double) Float.parseFloat("" + weightEdge.getText()));
                SparseActivity.this.sparse.edgeReady = 0;
                SparseActivity.this.sparse.buttonClicked = 0;
                SparseActivity.this.sparse.invalidate();
                return true;
            }
        });
        ((Button) findViewById(R.id.dijkstra)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                rezultate.setText(SparseActivity.this.sparse.Dijkstra());
            }
        });
        ((Button) findViewById(R.id.astar)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                rezultate.setText(SparseActivity.this.sparse.Astar());
            }
        });
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        if (this.sparse.animationthread.getStatus() == AsyncTask.Status.RUNNING) {
            this.sparse.animationthread.cancel(true);
        }
        super.onStop();
    }
}
