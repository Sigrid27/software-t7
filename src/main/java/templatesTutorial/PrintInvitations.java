package templatesTutorial;

import org.apache.velocity.VelocityContext;
import org.apache.velocity.Template;
import org.apache.velocity.app.Velocity;
import java.beans.XMLDecoder;
import java.io.*;
import java.util.List;

public class PrintInvitations {
    public static void main(String[] args) throws IOException {
        // 1. 读取 friends.xml 中的数据
        XMLDecoder decoder = new XMLDecoder(new BufferedInputStream(new FileInputStream("friends.xml")));
        List<Person> personList = (List<Person>) decoder.readObject();
        decoder.close();

        // 2. 配置 Velocity 引擎（默认读取类路径配置，此处直接使用默认）
        Velocity.init();

        // 3. 加载模板文件
        Template template = Velocity.getTemplate("invitation.vm");

        // 4. 准备输出文件（invitations.txt）
        FileWriter writer = new FileWriter("invitations.txt");
        VelocityContext context = new VelocityContext();

        // 5. 循环遍历数据，合并模板并写入文件
        for (Person person : personList) {
            context.put("person", person); // 将 Person 对象放入上下文
            template.merge(context, writer); // 合并模板与数据
        }

        // 6. 关闭资源
        writer.flush();
        writer.close();
        System.out.println("邀请信已生成到 invitations.txt 文件中");
    }
}