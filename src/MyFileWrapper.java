import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

final class MyFileWrapper extends javax.swing.filechooser.FileFilter implements java.io.FileFilter {
    private final FileNameExtensionFilter filter;

    public MyFileWrapper(String description, String... extensions) {
        this.filter = new FileNameExtensionFilter(description, extensions);
    }

    public boolean accept(File f) {
        return this.filter.accept(f);
    }

    public String getDescription() {
        return this.filter.getDescription();
    }
}