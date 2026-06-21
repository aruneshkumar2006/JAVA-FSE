interface Notifier{
    void send(String message);
}
class EmailNotifier implements Notifier{
    @Override
    public void send(String message){
        System.out.println("Email notification:"+message);
    }
}
abstract class NotifierDecorator implements Notifier{
    protected Notifier notifier;
    public NotifierDecorator(Notifier notifier){
        this.notifier = notifier;
    }
    @Override
    public void send(String message){
        notifier.send(message);
    }
}
class SMSNotifierDecorator extends NotifierDecorator{
    public SMSNotifierDecorator(Notifier notifier){
        super(notifier);
    }
    @Override
    public void send(String message){
        super.send(message);
        System.out.println("SMS notification:"+message);
    }
}
class SlackNotifierDecorator extends NotifierDecorator{
    public SlackNotifierDecorator(Notifier notifier){
        super(notifier);
    }
    @Override
    public void send(String message){
        super.send(message);
        System.out.println("Slack Notification:"+message);
    }
}
public class DecoratorPatternExample{
    public static void main(String[] args){
        System.out.println("Email only");
        Notifier emailnotifier = new EmailNotifier();
        emailnotifier.send("This is Email Notification");
        System.out.println();
        System.out.println("Email+SMS");
        Notifier smsnotifier = new SMSNotifierDecorator(new EmailNotifier());
        smsnotifier.send("this is sms and email notification");
        System.out.println();
        System.out.println("SMS+Email+Slack");
        Notifier allnotifier = new SMSNotifierDecorator(new SlackNotifierDecorator(new EmailNotifier()));
        allnotifier.send("This is sms,Email and Slack notification");

    }
}