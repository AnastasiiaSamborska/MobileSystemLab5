package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    Button btnLeft, btnRight, btnUp, btnDown;
    TextView txtPosition;


    static final int LEFT = 1;
    static final int RIGHT = 2;
    static final int UP = 4;
    static final int DOWN = 8;
    static final int START = 16;


    int[][] maze = {
            {10,  8, 10,  9},
            {28 + 16,  3,  0, 12},
            {12, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    int playerRow = 0;
    int playerCol = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);
        txtPosition = findViewById(R.id.txtPosition);

        findStartPosition();
        setupButtons();
        updateUI();
    }

    void findStartPosition() {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if ((maze[i][j] & START) != 0) {
                    playerRow = i;
                    playerCol = j;
                }
            }
        }
    }

    boolean canMove(int direction) {
        int value = maze[playerRow][playerCol];

        value = value & 15;

        return (value & direction) != 0;
    }

    boolean isInside(int row, int col) {
        return row >= 0 && row < maze.length &&
                col >= 0 && col < maze[0].length;
    }

    void move(int dRow, int dCol) {
        int newRow = playerRow + dRow;
        int newCol = playerCol + dCol;

        if (!isInside(newRow, newCol)) return;

        playerRow = newRow;
        playerCol = newCol;

        checkWin();
        updateUI();
    }

    void checkWin() {
        if (maze[playerRow][playerCol] == 0) {
            Intent intent = new Intent(this, ResultActivity.class);
            startActivity(intent);
            finish();
        }
    }

    void updateUI() {
        txtPosition.setText("Row: " + playerRow + " Col: " + playerCol);

        setButtonState(btnLeft, canMove(LEFT) && isInside(playerRow, playerCol - 1));
        setButtonState(btnRight, canMove(RIGHT) && isInside(playerRow, playerCol + 1));
        setButtonState(btnUp, canMove(UP) && isInside(playerRow - 1, playerCol));
        setButtonState(btnDown, canMove(DOWN) && isInside(playerRow + 1, playerCol));
    }

    void setButtonState(Button btn, boolean enabled) {
        btn.setEnabled(enabled);

        if (enabled) {
            btn.setBackgroundColor(0xFF4CAF50); // green
        } else {
            btn.setBackgroundColor(0xFF9E9E9E); // gray
        }
    }

    void setupButtons() {
        btnLeft.setOnClickListener(v -> {
            if (canMove(LEFT)) move(0, -1);
        });

        btnRight.setOnClickListener(v -> {
            if (canMove(RIGHT)) move(0, 1);
        });

        btnUp.setOnClickListener(v -> {
            if (canMove(UP)) move(-1, 0);
        });

        btnDown.setOnClickListener(v -> {
            if (canMove(DOWN)) move(1, 0);
        });
    }
}