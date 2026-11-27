import java.util.List;
import java.util.Set;

public class NotificationServiceDemo {
    private static final String EMAIL_CHANNEL_ID = "Email";
    private static final String SMS_CHANNEL_ID = "SMS";
    private static final String PUSH_CHANNEL_ID = "Push";

    private static final String ANNA_ID = "anna123";
    private static final String ANNA_NAME = "Анна";
    private static final String ANNA_EMAIL = "anna@example.com";
    private static final String ANNA_PHONE = null;

    private static final String BORIS_ID = "boris456";
    private static final String BORIS_NAME = "Борис";
    private static final String BORIS_EMAIL = "boris@example.com";
    private static final String BORIS_PHONE = "+1234567890";

    private static final String CLASSROOM_NOTIFICATION_TITLE = "Пара перенесена";
    private static final String CLASSROOM_NUMBER = "304";

    private static final String DEADLINE_NOTIFICATION_TITLE = "Напоминание о сдаче";
    private static final String ASSIGNMENT_NAME = "лабораторной № 5";
    private static final String DEADLINE_DATE = "13 ноября";

    private static final String EMAIL_SENT_FORMAT = "Email доставлен пользователю %s на адрес %s: %s%n";
    private static final String SMS_SENT_FORMAT = "SMS доставлен пользователю %s на номер %s: %s%n";
    private static final String PUSH_SENT_FORMAT = "Push доставлен пользователю %s на устройство %s: %s%n";

    private static final String SKIPPED_FORMAT = "Пропущено: %s для пользователя %s%n";
    private static final String DELIVERY_ERROR_FORMAT = "Ошибка доставки %s для пользователя %s: %s%n";

    private static final String EMAIL_MISSING_MESSAGE = "Email не указан";
    private static final String PHONE_MISSING_MESSAGE = "Телефон не указан";
    private static final String PUSH_ID_MISSING_MESSAGE = "ID устройства не указан";

    public static void main(String[] arguments) {
        User anna = new User(ANNA_ID, ANNA_NAME, ANNA_EMAIL, ANNA_PHONE,
                Set.of(EMAIL_CHANNEL_ID, SMS_CHANNEL_ID));
        User boris = new User(BORIS_ID, BORIS_NAME, BORIS_EMAIL, BORIS_PHONE,
                Set.of(SMS_CHANNEL_ID, PUSH_CHANNEL_ID));

        List<User> users = List.of(anna, boris);

        Notification classroomNotification =
                new ClassroomChangeNotification(CLASSROOM_NOTIFICATION_TITLE, CLASSROOM_NUMBER);
        Notification deadlineNotification =
                new DeadlineReminderNotification(DEADLINE_NOTIFICATION_TITLE, ASSIGNMENT_NAME, DEADLINE_DATE);

        NotificationChannel emailChannel = new EmailChannel();
        NotificationChannel smsChannel = new SmsChannel();
        NotificationChannel pushChannel = new PushChannel();

        NotificationService service = new NotificationService();

        System.out.println("--- Рассылка уведомления об изменении аудитории ---");
        service.broadcast(users, classroomNotification, List.of(emailChannel, smsChannel));

        System.out.println("--- Рассылка напоминания о дедлайне ---");
        service.broadcast(users, deadlineNotification, List.of(emailChannel, smsChannel, pushChannel));
    }

    private static abstract class Notification {
        private static final String TITLE_BODY_SEPARATOR = " ";

        private final String title;

        protected Notification(String title) {
            this.title = title;
        }

        public String format() {
            return title + TITLE_BODY_SEPARATOR + formatBody();
        }

        protected abstract String formatBody();
    }

    private static class ClassroomChangeNotification extends Notification {
        private static final String CLASSROOM_BODY_FORMAT = "в аудиторию %s";

        private final String roomNumber;

        public ClassroomChangeNotification(String title, String roomNumber) {
            super(title);
            this.roomNumber = roomNumber;
        }

        protected String formatBody() {
            return String.format(CLASSROOM_BODY_FORMAT, roomNumber);
        }
    }

    private static class DeadlineReminderNotification extends Notification {
        private static final String DEADLINE_BODY_FORMAT = "%s до %s";

        private final String assignmentName;
        private final String deadlineDate;

        public DeadlineReminderNotification(String title, String assignmentName, String deadlineDate) {
            super(title);
            this.assignmentName = assignmentName;
            this.deadlineDate = deadlineDate;
        }

        protected String formatBody() {
            return String.format(DEADLINE_BODY_FORMAT, assignmentName, deadlineDate);
        }
    }

    private static class User {
        private final String id;
        private final String name;
        private final String email;
        private final String phone;
        private final Set<String> allowedChannels;

        public User(String id, String name, String email, String phone, Set<String> allowedChannels) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.allowedChannels = allowedChannels;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone() {
            return phone;
        }

        public boolean isNotificationEnabled(String channelId) {
            return allowedChannels.contains(channelId);
        }
    }

    private interface NotificationChannel {
        String id();

        void send(User user, String message) throws NotificationDeliveryException;
    }

    private static class EmailChannel implements NotificationChannel {
        public String id() {
            return EMAIL_CHANNEL_ID;
        }

        public void send(User user, String message) throws NotificationDeliveryException {
            if (user.getEmail() == null) {
                throw new NotificationDeliveryException(EMAIL_MISSING_MESSAGE);
            }
            System.out.printf(EMAIL_SENT_FORMAT, user.getName(), user.getEmail(), message);
        }
    }

    private static class SmsChannel implements NotificationChannel {
        public String id() {
            return SMS_CHANNEL_ID;
        }

        public void send(User user, String message) throws NotificationDeliveryException {
            if (user.getPhone() == null) {
                throw new NotificationDeliveryException(PHONE_MISSING_MESSAGE);
            }
            System.out.printf(SMS_SENT_FORMAT, user.getName(), user.getPhone(), message);
        }
    }

    private static class PushChannel implements NotificationChannel {
        public String id() {
            return PUSH_CHANNEL_ID;
        }

        public void send(User user, String message) throws NotificationDeliveryException {
            if (user.getId() == null) {
                throw new NotificationDeliveryException(PUSH_ID_MISSING_MESSAGE);
            }
            System.out.printf(PUSH_SENT_FORMAT, user.getName(), user.getId(), message);
        }
    }

    private static class NotificationDeliveryException extends Exception {
        public NotificationDeliveryException(String message) {
            super(message);
        }
    }

    private static class NotificationService {
        public void broadcast(List<User> users, Notification notification, List<NotificationChannel> channels) {
            String message = notification.format();

            for (User user : users) {
                for (NotificationChannel channel : channels) {
                    if (!user.isNotificationEnabled(channel.id())) {
                        System.out.printf(SKIPPED_FORMAT, channel.id(), user.getName());
                        continue;
                    }
                    try {
                        channel.send(user, message);
                    } catch (NotificationDeliveryException exception) {
                        System.out.printf(DELIVERY_ERROR_FORMAT, channel.id(), user.getName(),
                                exception.getMessage());
                    }
                }
            }
        }
    }
}