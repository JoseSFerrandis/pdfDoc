import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Datos {
    public static List<Students> data = new ArrayList<>();

    public static void setDatos(){
        data.add(new Students( "Juanito","Ingenieria",6.7));
        data.add(new Students("Jaimito","Informática",8.3));
        data.add(new Students("Menganito","Química",9.2));
        data.add(new Students("Fulanito","Historia",7.3));
        data.add(new Students("Jorgito","Arte Moderno",5.2));
    }


    public static double averageGrade() {
        if (data.isEmpty()) {
            return 0.0;
        }
        double sumaDeNotas = 0;
        for (Students student : data) {
            sumaDeNotas += student.getGrade();
        }
        return sumaDeNotas / data.size();
    }

    public static double highestGrade() {
        if (data.isEmpty()) {
            return 0.0;
        }
        double higher = data.get(0).getGrade();
        for (Students student : data) {
            if (student.getGrade() > higher) {
                higher = student.getGrade();
            }
        }
        return higher;
    }
    public static double lowestGrade() {
        if (data.isEmpty()) {
            return 0.0;
        }
        double lower = data.get(0).getGrade();
        for (Students student : data) {
            if (student.getGrade() < lower) {
                lower = student.getGrade();
            }
        }
        return lower;
    }

    public static CategoryDataset getFormattedDataset() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        if (data.isEmpty()) {
            setDatos();
        }
        for (Students student : data) {
            dataset.addValue(student.getGrade(), "Class A", student.getName());
        }
        return dataset;
    }

    public static ChartPanel barras1() {
        CategoryDataset dataset = Datos.getFormattedDataset();
        JFreeChart graficaSimp = ChartFactory.createBarChart( "Class A", "Student","Note", dataset, PlotOrientation.HORIZONTAL, true, true, false);
        graficaSimp.setBackgroundPaint(Color.yellow.brighter());
        return new ChartPanel(graficaSimp);
    }

    public static void guardarGraficaPNG() throws IOException {
        File imagesDir = new File("src/images");
        if (!imagesDir.exists()) {
            imagesDir.mkdirs();
        }
        File fichero = new File("src/images/imagen"+".png");
        ChartUtilities.saveChartAsPNG(fichero, barras1().getChart(), 500, 500);

    }

}



