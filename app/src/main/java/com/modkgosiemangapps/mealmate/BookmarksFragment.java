package com.modkgosiemangapps.mealmate;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class BookmarksFragment extends Fragment {

    private RecyclerView bookmarksRecyclerView;
    private BookmarkAdapter bookmarkAdapter;
    private List<Meal> bookmarkList;
    private DatabaseReference databaseReference;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        // Initialize RecyclerView and list
        bookmarksRecyclerView = view.findViewById(R.id.bookmarksRecyclerView);
        bookmarksRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        bookmarkList = new ArrayList<>();
        bookmarkAdapter = new BookmarkAdapter(bookmarkList);
        bookmarksRecyclerView.setAdapter(bookmarkAdapter);

        // Get the current authenticated user
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        // Reference to Firebase
        databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(userId).child("meals");

        // Fetch data
        fetchBookmarks();

        return view;
    }

    private void fetchBookmarks() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                bookmarkList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Meal meal = dataSnapshot.getValue(Meal.class);
                    if (meal != null) {
                        bookmarkList.add(meal);
                    }
                }
                bookmarkAdapter.notifyDataSetChanged();
                if (bookmarkList.isEmpty()) {
                    Toast.makeText(getContext(), "No bookmarks found!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Failed to load bookmarks: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
