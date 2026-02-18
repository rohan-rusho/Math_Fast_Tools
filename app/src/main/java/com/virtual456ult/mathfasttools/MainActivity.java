package com.virtual456ult.mathfasttools;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CoordinatorLayout coordinatorLayout = findViewById(R.id.main);
        AnimationDrawable animationDrawable = (AnimationDrawable) coordinatorLayout.getBackground();
        animationDrawable.setEnterFadeDuration(2000);
        animationDrawable.setExitFadeDuration(4000);
        animationDrawable.start();

        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tabs);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        setupViewPager();
        setupBottomNavigation();
    }

    private void setupViewPager() {
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        adapter.addFragment(new PercentageFragment(), "Percentage");
        adapter.addFragment(new FractionFragment(), "Fraction");
        adapter.addFragment(new EquationFragment(), "Equation");
        adapter.addFragment(new MultiplicationFragment(), "Multiply");
        adapter.addFragment(new PrimeCheckerFragment(), "Prime");
        adapter.addFragment(new AverageMedianFragment(), "Average");
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(adapter.getFragmentTitle(position))
        ).attach();

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                bottomNavigationView.getMenu().getItem(position).setChecked(true);
            }
        });
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_percentage) {
                viewPager.setCurrentItem(0);
            } else if (itemId == R.id.navigation_fraction) {
                viewPager.setCurrentItem(1);
            } else if (itemId == R.id.navigation_equation) {
                viewPager.setCurrentItem(2);
            } else if (itemId == R.id.navigation_multiply) {
                viewPager.setCurrentItem(3);
            } else if (itemId == R.id.navigation_prime) {
                viewPager.setCurrentItem(4);
            } else if (itemId == R.id.navigation_average) {
                viewPager.setCurrentItem(5);
            }
            return true;
        });
    }
}
