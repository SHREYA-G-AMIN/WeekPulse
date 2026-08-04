package service;

public class ResetLinkService {
    public void deliver(String email, String resetUrl) {
        // Provider-neutral and safe for local/demo environments. Replace this
        // adapter with an explicitly approved transactional email provider.
        System.out.println("WeekPulse password reset for " + email + ": " + resetUrl);
    }
}
