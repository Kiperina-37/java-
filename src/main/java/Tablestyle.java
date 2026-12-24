import java.awt.*;
  import javax.swing.*;
import javax.swing.table.*;

//统一表格的样式和表格模型
   public class Tablestyle {
    private Tablestyle()
    {
     }
    //设置行高、字体、选中颜色、网格和表头样式
    public static void style(JTable table)
      {
        table.setRowHeight(30);
        table.setFont(Fonts.of("Microsoft YaHei UI",  0,14));
        table.setSelectionBackground(Colour.Colourset.ACCENT_LIGHT.tocolor());
           table.setSelectionForeground(Colour.Colourset.TEXT_PRIMARY.tocolor());
        table.setGridColor(Colour.Colourset.BORDER_LIGHT.tocolor());
        table.setShowGrid(true);
       table.setFillsViewportHeight(true);
        JTableHeader header=table.getTableHeader();
        header.setFont(Fonts.of("Microsoft YaHei UI",1,  14));
       header.setBackground(Colour.Colourset.ACCENT.tocolor());
        header.setForeground(Colour.Colourset.WHITE.tocolor());
           header.setReorderingAllowed(false);
        header.setOpaque(true);
      }

      //创建不可编辑的表格模型
      public static DefaultTableModel model(String[] cols, Object[][] data){
        return new DefaultTableModel(data,cols){
            @Override
            public boolean isCellEditable(int row, int col)
             {
               return false;
            }
        };
      }

       //按传入的像素数组设置各列宽度，最后一列自动伸缩
       public static void widths(JTable t,int... px)
        {
          t.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
          for(int i=0;i<px.length&&i<t.getColumnCount();i++)
           {
             t.getColumnModel().getColumn(i).setPreferredWidth(px[i]);
          }
       }
}
