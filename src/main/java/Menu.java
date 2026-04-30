import javax.security.auth.login.LoginException;
import java.util.List;

public class Menu {
    private UserManager userManager;

    public Menu() {
        try {
            userManager = new UserManager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mainMenu() {
        refresh();
        System.out.println("--- Main menu ---");
        System.out.println("1. Create a new user");
        System.out.println("2. Log in");
        System.out.println("0. Quit");
        String answer = IO.readln(":");

        try {
            switch (Integer.parseInt(answer)) {
                case 1:
                    createUser();
                    break;
                case 2:
                    login();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid input");
                    mainMenu();
                    break;
            }
        } catch (RuntimeException | CreateUserException e) {
            System.out.println("Invalid input");
            continuePrompt();
            mainMenu();
        } catch (LoginException e) {
            System.out.println("Wrong username or password, please try again");
            continuePrompt();
            mainMenu();
        }
    }

    public void createUser() throws CreateUserException {
        refresh();
        System.out.println("--- Create a new user ---");
        System.out.println("Please enter your name:");
        String name = IO.readln(":");
        System.out.println("Please enter your password:");
        String password = IO.readln(":");

        userManager.createUser(name, password);

        System.out.println("User '" + name + "' has been created");
        continuePrompt();
        mainMenu();
    }

    public void login() throws LoginException {
        refresh();
        System.out.println("--- Log in ---");
        System.out.println("Please enter your username:");
        String name = IO.readln(":");
        System.out.println("Please enter your password:");
        String password = IO.readln(":");

        userManager.login(name, password);
        userScreen();
    }

    private void continuePrompt() {
        System.out.println(UIMessages.CONTINUE);
        IO.readln(":");
    }

    private void printNotes() throws GetNoteException {
        List<Note> notes = userManager.getNotes();
        for (Note note : notes) {
            System.out.println(note);
        }
    }

    public void userScreen() {
        refresh();
        System.out.println("--- User screen ---");
        System.out.println("1. Show notes");
        System.out.println("2. Add note");
        System.out.println("3. Delete note");
        System.out.println("4. Update note");
        System.out.println("5. Change password");
        System.out.println("0. Quit");
        String answer = IO.readln(":");
        try {
            switch (Integer.parseInt(answer.trim())) {
                case 1 -> {
                    System.out.println("--- Notes ---");
                    printNotes();
                    continuePrompt();
                    userScreen();
                }
                case 2 -> {
                    System.out.println("--- Notes ---");
                    System.out.println("Please enter the note you would like to add:");
                    String content = IO.readln(":");
                    userManager.addNote(content);
                    System.out.println("Note added successfully!");
                    continuePrompt();
                    userScreen();
                }
                case 3 -> {
                    System.out.println("--- Notes ---");
                    printNotes();
                    System.out.println("Please enter the ID of the note you would like to delete:");
                    String id = IO.readln(":");
                    userManager.deleteNote(Integer.parseInt(id.trim()));
                    System.out.println("Note deleted successfully!");
                    continuePrompt();
                    userScreen();
                }
                case 4 -> {
                    System.out.println("--- Notes ---");
                    printNotes();
                    System.out.println("Please enter the ID of the note you would like to update:");
                    String id = IO.readln(":");
                    System.out.println("Please enter the new content of the note:");
                    String content = IO.readln(":");
                    userManager.updateNote(Integer.parseInt(id.trim()), content);
                    System.out.println("Note updated successfully!");
                    continuePrompt();
                    userScreen();
                }
                case 5 -> {
                    System.out.println("--- Change password ---");
                    System.out.println("Please enter your current password:");
                    String currentPassword = IO.readln(":");
                    System.out.println("Please enter the new password:");
                    String newPassword = IO.readln(":");
                    userManager.changePassword(currentPassword, newPassword);
                    System.out.println("Password changed successfully!");
                    continuePrompt();
                    mainMenu();
                }
                case 0 -> {
                    userManager.logOut();
                    mainMenu();
                }
            }
        } catch (AddNoteException e) {
            System.out.println("Could not add note");
        } catch (DeleteNoteException e) {
            System.out.println("Could not delete note");
        }  catch (UpdateNoteException e) {
            System.out.println("Could not update note");
        }  catch (GetNoteException e) {
            System.out.println("Could not get note");
        } catch (Exception e) {
            System.out.println("Unexpected error");
        } finally {
            continuePrompt();
            // userManager.logOut();
            // mainMenu();
            userScreen();
        }
    }

    private void refresh() {
        System.out.println("\n\n\n\n\n\n\n\n\n\n");
    }
}

