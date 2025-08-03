package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("-- CONTACTS MANAGER -- \n");
        String firstname;
        String lastname;
        String email;
        String phone;
        ArrayList<Contact> contacts = new ArrayList<>();;
        Contact contact;
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("1. Add a contact");
            System.out.println("2. Display all contacts");
            System.out.println("3. Search a contact by name");
            System.out.println("4. Delete a contact by name");
            System.out.println("5. Modify contact");
            System.out.println("6. Exit");
            int choice = input.nextInt();
            input.nextLine();
            if(choice == 6){
                break;
            }
            switch(choice){
                case 1:
                    System.out.println("Enter first name");
                    firstname = input.nextLine();
                    System.out.println("Enter last name");
                    lastname = input.nextLine();
                    System.out.println("Enter email");
                    email = input.nextLine();
                    System.out.println("Enter phone");
                    phone = input.nextLine();
                    contact = new Contact(firstname,lastname,email,phone);
                    contacts.add(contact);
                    System.out.println(contact.toString());
                    break;
                case 2:
                    System.out.println("-- YOUR CONTACTS --");
                    for(Contact c : contacts){
                        System.out.println(c.toString());
                    }
                    break;
                case 3:
                    System.out.println("Enter contact name");
                    firstname = input.nextLine();
                    System.out.println("Contacts found : ");
                    for(Contact c : contacts){
                        if(c.getFirstName().equalsIgnoreCase(firstname)){
                            System.out.println(c.toString() + "\n");
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter contact name");
                    firstname = input.nextLine();
                    //Iterator permet d'éviter des erreurs/exceptions lors de la suppression
                    Iterator<Contact> it = contacts.iterator();
                    while(it.hasNext()){
                        Contact c = it.next();
                        if(c.getFirstName().equalsIgnoreCase(firstname)){
                            it.remove();
                            System.out.println(c.toString());
                            System.out.println("-- IS DELETED --");
                        }
                    }
                    break;
                case 5:
                    System.out.println("Enter contact name");
                    firstname = input.nextLine();
                    for(Contact c : contacts){
                        if(c.getFirstName().equals(firstname)){
                            System.out.println("Enter new first name");
                            String newFirstName = input.nextLine();
                            if(newFirstName != null && !newFirstName.isEmpty()){
                                c.setFirstName(newFirstName);
                            }
                            System.out.println("Enter new last name");
                            String newLastName = input.nextLine();
                            if(newLastName != null && !newLastName.isEmpty()){
                                c.setLastName(newLastName);
                            }
                            System.out.println("Enter new email");
                            String newEmail = input.nextLine();
                            if(newEmail != null && !newEmail.isEmpty()){
                                c.setEmail(newEmail);
                            }
                            System.out.println("Enter new phone");
                            String newPhone = input.nextLine();
                            if(newPhone != null && !newPhone.isEmpty()){
                                c.setPhone(newPhone);
                            }
                        }
                    }
                    break;
            }
        }
        input.close();
    }
}