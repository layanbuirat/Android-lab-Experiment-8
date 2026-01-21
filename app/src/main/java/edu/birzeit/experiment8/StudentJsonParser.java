package edu.birzeit.experiment8;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class StudentJsonParser {

    public static List<Student> getObjectFromJson(String json) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
            if (json == null || json.isEmpty()) {
                return new ArrayList<>();
            }
        }

        List<Student> students = new ArrayList<>();
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                Student student = new Student();

                student.setID(jsonObject.getInt("id"));
                student.setName(jsonObject.getString("name"));

                // جرب تضيف email أو username بدل age
                if (jsonObject.has("email")) {
                    student.setAge(25.0); // قيمة افتراضية
                } else {
                    student.setAge(20.0);
                }

                students.add(student);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return students;
    }
}