package com.example.rs_courses_list_app;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Course> courses = DataSource.loadCourses();
        CourseAdapter adapter = new CourseAdapter(courses);
        recyclerView.setAdapter(adapter);
    }


    //  Model Class

    public static class Course {
        private final int titleResId;
        private final int count;
        private final int imageResId;

        public Course(int titleResId, int count, int imageResId) {
            this.titleResId = titleResId;
            this.count = count;
            this.imageResId = imageResId;
        }

        public int getTitleResId() {
            return titleResId;
        }

        public int getCount() {
            return count;
        }

        public int getImageResId() {
            return imageResId;
        }
    }


    //  Data Source Class

    public static class DataSource {
        public static List<Course> loadCourses() {
            List<Course> courses = new ArrayList<>();
            courses.add(new Course(R.string.architecture, 58, R.drawable.ic_architecture));
            courses.add(new Course(R.string.automotive, 30, R.drawable.ic_automotive));
            courses.add(new Course(R.string.biology, 90, R.drawable.ic_biology));
            courses.add(new Course(R.string.crafts, 121, R.drawable.ic_crafts));
            courses.add(new Course(R.string.business, 78, R.drawable.ic_business));
            courses.add(new Course(R.string.culinary, 118, R.drawable.ic_culinary));
            courses.add(new Course(R.string.design, 423, R.drawable.ic_design));
            courses.add(new Course(R.string.ecology, 28, R.drawable.ic_ecology));
            courses.add(new Course(R.string.engineering, 67, R.drawable.ic_engineering));
            courses.add(new Course(R.string.fashion, 92, R.drawable.ic_fashion));
            courses.add(new Course(R.string.finance, 100, R.drawable.ic_finance));
            courses.add(new Course(R.string.film, 165, R.drawable.ic_film));
            courses.add(new Course(R.string.gaming, 37, R.drawable.ic_gaming));
            courses.add(new Course(R.string.geology, 290, R.drawable.ic_geology));
            return courses;
        }
    }


    //  RecyclerView Adapter Class

    private static class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
        private final List<Course> courseList;

        public CourseAdapter(List<Course> courseList) {
            this.courseList = courseList;
        }

        @NonNull
        @Override
        public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_course_card, parent, false);
            return new CourseViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
            Course course = courseList.get(position);
            holder.bind(course);
        }

        @Override
        public int getItemCount() {
            return courseList.size();
        }

        static class CourseViewHolder extends RecyclerView.ViewHolder {
            private final ImageView ivCourseImage;
            private final TextView tvCourseTitle;
            private final TextView tvCourseCount;

            public CourseViewHolder(@NonNull View itemView) {
                super(itemView);
                ivCourseImage = itemView.findViewById(R.id.iv_course_image);
                tvCourseTitle = itemView.findViewById(R.id.tv_course_title);
                tvCourseCount = itemView.findViewById(R.id.tv_course_count);
            }

            public void bind(Course course) {
                ivCourseImage.setImageResource(course.getImageResId());
                tvCourseTitle.setText(course.getTitleResId());
                tvCourseCount.setText(String.valueOf(course.getCount()));
            }
        }
    }
}