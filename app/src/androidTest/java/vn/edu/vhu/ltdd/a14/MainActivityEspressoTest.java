package vn.edu.vhu.ltdd.a14;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void manChinh_hienThiThongKe() {
        onView(withId(R.id.tvThongKe)).check(matches(isDisplayed()));
    }

    @Test
    public void formThem_nhapDiemSaiKieu_baoLoiTrenOInput() {
        onView(withId(R.id.fabThem)).perform(click());
        onView(withId(R.id.edtMaSv)).perform(replaceText("2410106399"), closeSoftKeyboard());
        onView(withId(R.id.edtHoTen)).perform(replaceText("Nguyen Van D"), closeSoftKeyboard());
        onView(withId(R.id.edtDiem)).perform(replaceText("tám"), closeSoftKeyboard());
        onView(withId(R.id.btnLuu)).perform(click());
        onView(withId(R.id.edtDiem)).check(matches(hasErrorText("Điểm phải là số")));
    }
}
