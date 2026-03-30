package com.example.q1;



import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import java.util.List;

public class ShowContactsFragment extends Fragment {

    RecyclerView recyclerView;

    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_show_contacts,
                container,
                false);

        recyclerView = view.findViewById(R.id.recyclerView);

        ContactDatabase db = Room.databaseBuilder(
                        getContext(),
                        ContactDatabase.class,
                        "contacts_db")
                .allowMainThreadQueries()
                .build();

        List<Contact> list = db.contactDao().getAllContacts();

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext()));

        recyclerView.setAdapter(new ContactAdapter(list));

        return view;
    }
}