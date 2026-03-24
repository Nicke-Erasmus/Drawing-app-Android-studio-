package com.example.drawingapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class MyDrawingView extends View {
    private Paint currentPaint;
    private Path currentPath;
    private List<Stroke> strokes;

    private static class Stroke {
        Path path;
        Paint paint;

        Stroke(Path path, Paint paint) {
            this.path = path;
            this.paint = paint;

        }
    }

    public MyDrawingView(Context context,AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MyDrawingView(Context context) {
        super(context);
        init();
    }

    private void init() {
       strokes = new ArrayList<>();

       currentPaint = new Paint();
       currentPaint.setColor(Color.BLACK);
       currentPaint.setStrokeWidth(10f);
       currentPaint.setStyle(Paint.Style.STROKE);
       currentPaint.setAntiAlias(true);

       currentPath = new Path();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        //Draw all previous strokes
        for (Stroke stroke: strokes) {
            canvas.drawPath(stroke.path,stroke.paint);
        }

        if (!(currentPath == null)) {
            canvas.drawPath(currentPath,currentPaint);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                currentPath = new Path();
                currentPath.moveTo(x, y);
                invalidate();
                return true;

            case MotionEvent.ACTION_MOVE:
                currentPath.lineTo(x, y);
                invalidate();
                break;

            case MotionEvent.ACTION_UP:
                strokes.add(new Stroke(currentPath, new Paint(currentPaint)));
                currentPath = null;
                invalidate();
                break;
        }
        return true;
    }

    //Change paint color
    public void setPaintColor(int color) {
        currentPaint.setColor(color);
    }

    //Clear canvas
    public void clearCanvas() {
        strokes.clear();
        currentPath = null;
        invalidate();
    }
}
