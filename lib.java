import java.util.Scanner;
class libaray{
    //instance variable
    int std_id,book_id;
    String std_name,book_name;
    //constructor
    libaray(int std_id,int book_id,String book_name,String std_name){
        this.std_name=std_name;
        this.book_name=book_name;
        this.book_id=book_id;
        this.std_id=std_id;
    }
    void details(){
        System.out.println("----libaray management System------");
    }
}
//displayy
class displaydetails{
    void display(){
        System.out.println("1. Add book");
        System.out.println("2. view book");
        System.out.println("3. search book");
        System.out.println("4. issues book");
        System.out.println("5. return book");
        System.out.println("6. exit");
}
}
//add
class addbooks{
    void addbook(String book_name,int book_id){
        System.out.println("book name:" +book_name);
        System.out.println("book id:" +book_id);
        System.out.println("books added successfully");
    }
}
//view
class viewbooks{
    void viewbook(int std_id,int book_id,String std_name,String book_name){
        System.out.println("book name:" +book_name);
        System.out.println("book id:" +book_id);
        System.out.println("book owned:" +std_name);
        System.out.println("student id:" +std_id);
    }
}
//search
class searchbooks{
    void search(int book_id,String book_name){
        System.out.println("book name is:" +book_name);
        System.out.println("book id is:" +book_id);
    }
}
//issuses
class issuebook{
    void issues(String std_name,int std_id,String book_name,int book_id,String issue_date){
        System.out.println("issued student name is:" +std_name);
        System.out.println("issued student id is:" +std_id);
        System.out.println("issued book name is:" +book_name);
        System.out.println("issued book id is:" +book_id);
        System.out.println("issued date is:" +issue_date);
    }
}
//return
class returndetails{
    void returns(String returnname,int returnid,String returnbookname,int returnbookid,String return_date){
        System.out.println("book name is:" +returnname);
        System.out.println("book id is:" +returnid);
        System.out.println("student name is:" +returnbookname);
        System.out.println("student id is:" +returnbookid);
        System.out.println("returned date is:" +return_date);
        
    }
}

public class lib{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //obj create
        libaray l=new libaray(0,0, " "," ");
        displaydetails d=new displaydetails();
        addbooks a=new addbooks();
        viewbooks v=new viewbooks();
        searchbooks s=new searchbooks();
        issuebook i=new issuebook();
        returndetails r=new returndetails();

        l.details();
        d.display();

        //input
        System.out.println("enter a choice:");
        int choice=sc.nextInt();
        sc.nextLine();


        //switch
        switch(choice){
            case 1:{
                System.out.println("enter a book name:");
                String book_name=sc.nextLine();

                System.out.println("enter a book id:");
                int book_id=sc.nextInt();

                a.addbook(book_name,book_id);
                break;
        }
            case 2:{
                System.out.println("enter a student id:");
                int std_id=sc.nextInt();

                System.out.println("enter a book id:");
                int book_id=sc.nextInt();
                sc.nextLine();
                 System.out.println("enter a student name:");
                String std_name=sc.nextLine();

                System.out.println("enter a book name:");
                String book_name=sc.nextLine();

                v.viewbook(std_id,book_id,std_name,book_name);
                break;
            }
            case 3:{
                System.out.println("enter a book is:");
                int searchid=sc.nextInt();
                sc.nextLine();
                System.out.println("enter a book name:");
                String searchbook=sc.nextLine();
                s.search(searchid,searchbook);
                break;
            }
            case 4:{
                System.out.println("enter student name:");
                String issuename=sc.nextLine();
                System.out.println("enter student id:");
                int issueid=sc.nextInt();
                sc.nextLine();
                System.out.println("enter book name:");
                String issuebookname=sc.nextLine();
                System.out.println("enter book id:");
                int issuebookid=sc.nextInt();
                sc.nextLine();
                System.out.println("enter issues date:");
                String issuedate=sc.nextLine();
                i.issues(issuename,issueid,issuebookname,issuebookid,issuedate);
                break;
            }
            case 5:{
                System.out.println("enter student name:");
                String returnname=sc.nextLine();
                System.out.println("enter book name:");
                String returnbookname=sc.nextLine();
                System.out.println("enter student id:");
                int returnid=sc.nextInt();
                System.out.println("enter book id:");
                int returnbookid=sc.nextInt();
                sc.nextLine();
                System.out.println("enter return date:");
                String returndate=sc.nextLine();
                r.returns(returnname,returnid,returnbookname,returnbookid,returndate);
                break;
            }
            case 6:
                System.out.println("thank youu!");
                break;
            default:
                System.out.println("invalid choice");
        }
        sc.close();
    }
}



