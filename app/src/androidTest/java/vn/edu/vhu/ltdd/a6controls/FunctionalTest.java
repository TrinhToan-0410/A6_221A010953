package vn.edu.vhu.ltdd.a6controls;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.*;

@RunWith(AndroidJUnit4.class)
public class FunctionalTest {
    @Test public void validateConfirmAndReset() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            onView(withId(R.id.btnXacNhan)).perform(scrollTo(), click());
            onView(withId(R.id.edtHoTen)).check(matches(hasErrorText("Không được để trống")));
            onView(withId(R.id.edtHoTen)).perform(scrollTo(), replaceText("Nguyen Van An"), closeSoftKeyboard());
            onView(withId(R.id.edtMssv)).perform(scrollTo(), replaceText("123"), closeSoftKeyboard());
            onView(withId(R.id.btnXacNhan)).perform(scrollTo(), click());
            onView(withId(R.id.edtMssv)).check(matches(hasErrorText("MSSV phải gồm đúng 10 chữ số")));
            onView(withId(R.id.edtMssv)).perform(scrollTo(), replaceText("1234567890"), closeSoftKeyboard());
            onView(withId(R.id.rbChinhQuy)).perform(scrollTo(), click());
            onView(withId(R.id.cbSang)).perform(scrollTo(), click());
            onView(withId(R.id.cbToi)).perform(scrollTo(), click());
            onView(withId(R.id.tvSoBuoi)).check(matches(withText("Số buổi đã chọn: 2")));
            scenario.recreate();
            onView(withId(R.id.tvSoBuoi)).check(matches(withText("Số buổi đã chọn: 2")));
            onView(withId(R.id.btnXacNhan)).perform(scrollTo(), click());
            onView(withId(R.id.tvTomTat)).check(matches(withText(allOf(containsString("Nguyen Van An"), containsString("1234567890"), containsString("Sáng, Tối")))));
            onView(withId(R.id.btnQuayLai)).perform(click());
            onView(withId(R.id.btnLamLai)).perform(scrollTo(), click());
            onView(withId(R.id.edtHoTen)).check(matches(withText("")));
            onView(withId(R.id.edtMssv)).check(matches(withText("")));
            onView(withId(R.id.cbSang)).check(matches(isNotChecked()));
            onView(withId(R.id.tvSoBuoi)).check(matches(withText("Số buổi đã chọn: 0")));
        }
    }
}
