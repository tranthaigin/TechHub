package Utils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class SessionUtil {

    public static void set(HttpServletRequest request, String key, Object value) {
        HttpSession session = request.getSession();
        session.setAttribute(key, value);
    }

    public static Object get(HttpServletRequest request, String key) {
        HttpSession session = request.getSession(false);
        if(session == null) return null;
        return session.getAttribute(key);
    }

    public static void remove(HttpServletRequest request, String key) {
        HttpSession session = request.getSession(false);
        if(session != null) session.removeAttribute(key);
    }

    public static boolean isLogin(HttpServletRequest request) {
        return get(request, "user") != null;
    }
}
