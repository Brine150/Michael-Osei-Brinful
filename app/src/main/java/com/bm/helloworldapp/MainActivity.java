package com.bm.helloworldapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView imageView;
MyEvenNumber myEvenNumber;
MyLoop myLoop;
MyMultiplicationTable myMultiplicationTable;
MyNumbers myNumbers;
MySquare mySquare;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        imageView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondScreen.class);
            startActivity(intent);
        });

        myEvenNumber = new MyEvenNumber();
        String result = myEvenNumber.isEven(5);
        System.out.println(result);

        myLoop = new MyLoop();
        String[] array = {"tomato", "potato", "carrot", "beef", "chicken","cucumber","apple","banana","orange"};
        myLoop.printArrayElements(array);

        myMultiplicationTable = new MyMultiplicationTable();
        String multiplicationTable = myMultiplicationTable.getMultiplicationTable(5);
        System.out.println(multiplicationTable);

        myNumbers = new MyNumbers();
        int sum = myNumbers.addNumbers(5, 3);
        System.out.println(sum);

        mySquare = new MySquare();
        double square = mySquare.calculateSquare(5.0);
        System.out.println(square);












    }
}