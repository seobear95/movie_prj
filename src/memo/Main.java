package memo;

import memo.dao.MemoDAO;
import memo.vo.MemoVO;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        MemoDAO dao = new MemoDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n======= 메모 프로그램 =======");
            System.out.println("1. 메모 등록");
            System.out.println("2. 메모 전체 조회");
            System.out.println("3. 메모 검색");
            System.out.println("4. 메모 수정");
            System.out.println("5. 메모 삭제");
            System.out.println("0. 종료");
            System.out.print("선택 ➜ ");

            int menu = sc.nextInt();
            sc.nextLine();

            if (menu == 0) {
                System.out.println("종료합니다.");
                break;
            }

            switch (menu) {

                case 1:
                    System.out.print("dd: ");
                    String content = sc.nextLine();
                    dao.insert(content);
                    System.out.println("안녕하세여!");
                    break;

                case 2:
                    List<MemoVO> list = dao.selectAll();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("검색할 키워드: ");
                    String keyword = sc.nextLine();
                    dao.search(keyword).forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("수정할 메모 ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("새 내용: ");
                    String newContent = sc.nextLine();

                    dao.update(uid, newContent);
                    System.out.println("수정완료!");
                    break;

                case 5:
                    System.out.print("삭제할 메모 ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    dao.delete(did);
                    System.out.println("삭제완료!");
                    break;

                default:
                    System.out.println("잘못된 입력!");
            }
        }
    }
}
