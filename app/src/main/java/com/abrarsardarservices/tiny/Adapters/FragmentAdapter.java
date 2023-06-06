package com.abrarsardarservices.tiny.Adapters;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.abrarsardarservices.tiny.Fragments.Friendlist;
import com.abrarsardarservices.tiny.Fragments.Posts;
import com.abrarsardarservices.tiny.Fragments.Videos;

public class FragmentAdapter extends FragmentPagerAdapter{

    public FragmentAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }


    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new Posts();

            case 1:
                return new Videos();

            case 2:
                return new Friendlist();

            default:
                return new Posts();

        }

    }

    @Override
    public int getCount() {
        return 3;
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        String title = null;
        if(position == 0) {
            title = "Posts";

        } else if(position == 1) {
            title = "Videos";

        } else if(position == 2) {
            title = "Friends";

        }
        return title;
    }
}
