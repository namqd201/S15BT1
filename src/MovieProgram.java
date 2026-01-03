import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MovieProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("\nChon chuc nang:");
            System.out.println("1. Them phim");
            System.out.println("2. Xoa phim");
            System.out.println("3. Sua phim");
            System.out.println("4. Hien thi phim");
            System.out.println("5. Tim kiem phim theo ten");
            System.out.println("6. Loc phim theo rating");
            System.out.println("7. Thoat");
            System.out.print("Chon: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Nhap ID phim: ");
                        String id = sc.nextLine();

                        System.out.print("Nhap tieu de phim: ");
                        String title = sc.nextLine();

                        System.out.print("Nhap dao dien: ");
                        String director = sc.nextLine();

                        System.out.print("Nhap ngay phat hanh (dd-MM-yyyy): ");
                        LocalDate date = LocalDate.parse(sc.nextLine(), formatter);

                        System.out.print("Nhap rating: ");
                        double rating = Double.parseDouble(sc.nextLine());

                        manager.add(new Movie(id, title, director, date, rating));
                        System.out.println("Phim da duoc them thanh cong.");
                        break;

                    case 2:
                        System.out.print("Nhap ID phim can xoa: ");
                        String removeId = sc.nextLine();
                        boolean removed = false;

                        for (int i = 0; i < manager.getAll().size(); i++) {
                            Movie m = manager.getAll().get(i);
                            if (m.getId().equals(removeId)) {
                                manager.remove(i);
                                removed = true;
                                System.out.println("Xoa phim thanh cong.");
                                break;
                            }
                        }

                        if (!removed) {
                            System.out.println("Khong tim thay phim.");
                        }
                        break;

                    case 3:
                        System.out.print("Nhap ID phim can sua: ");
                        String editId = sc.nextLine();

                        for (Movie m : manager.getAll()) {
                            if (m.getId().equals(editId)) {
                                System.out.print("Nhap tieu de moi: ");
                                m.setTitle(sc.nextLine());

                                System.out.print("Nhap dao dien moi: ");
                                m.setDirector(sc.nextLine());

                                System.out.print("Nhap rating moi: ");
                                m.setRating(Double.parseDouble(sc.nextLine()));

                                System.out.println("Cap nhat thanh cong.");
                                break;
                            }
                        }
                        break;

                    case 4:
                        if (manager.isEmpty()) {
                            System.out.println("Danh sach phim rong.");
                        } else {
                            for (Movie m : manager.getAll()) {
                                System.out.println(m);
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Nhap ten phim can tim: ");
                        String keyword = sc.nextLine().toLowerCase();

                        for (Movie m : manager.getAll()) {
                            if (m.getTitle().toLowerCase().contains(keyword)) {
                                System.out.println(m);
                            }
                        }
                        break;

                    case 6:
                        System.out.print("Nhap rating toi thieu: ");
                        double minRating = Double.parseDouble(sc.nextLine());

                        for (Movie m : manager.getAll()) {
                            if (m.getRating() >= minRating) {
                                System.out.println(m);
                            }
                        }
                        break;

                    case 7:
                        System.out.println("Thoat chuong trinh.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Loi: Du lieu nhap vao khong hop le!");
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }
}
