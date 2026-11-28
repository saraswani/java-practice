
package studentmanagement;

public class AutoSaveTask implements Runnable {

    private final StudentManager manager;

    public AutoSaveTask(StudentManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            try {

                Thread.sleep(30000);

                manager.saveToFile();

                System.out.println(
                    "\n[Background task] Student records auto-saved."
                );

                System.out.print("Choose an option: ");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }
    }
}
