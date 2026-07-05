import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class MyPhotoView extends MyJFrame {
    private String [] pictureList = {};
    private int pictureIndex = -1;
    private ZoomablePhoto view = new ScrollablePhoto();
    public static void main(String [] args) {
        new MyPhotoView();
    }

    public MyPhotoView() {
        setTitle("图片查看器");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        createToolBarButtons();
        boolean[] enabled = {true, false, false, false, true};
        setToolBarComponentsEnabled(enabled);
        getContentPane().add(new JScrollPane(view));
        showCurrentPicture();
        setVisible(true);
    }

    private class ToolbarButton extends JButton {
        public ToolbarButton(String text, String icon, ActionListener l) {
            super(text, new ImageIcon(icon));
            addActionListener(l);
        }
    }

    private void createToolBarButtons() {
        JComponent[] toolbarButtons = new JComponent[5];
        toolbarButtons[0] = new ToolbarButton("打开/查找", "icons/open.png", new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                choosePictures();
                showCurrentPicture();
            }
        });
        toolbarButtons[1] = new ToolbarButton("放大", "icons/list-add.png", new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.setZoomFactor(view.getZoomFactor() * 1.1f);
            }
        });
        toolbarButtons[2] = new ToolbarButton("缩小", "icons/list-remove.png", new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.setZoomFactor(view.getZoomFactor() * 0.9f);
            }
        });
        toolbarButtons[3] = new ToolbarButton("旋转", "icons/rotating.png", new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.rotate();
            }
        });
        toolbarButtons[4] = new ToolbarButton("退出", "icons/system-log-out.png", new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        addToolBarComponents(toolbarButtons);
    }

    private void choosePictures() {
        MyFileChooser fc = new MyFileChooser(new MyFileWrapper("图片文件", "jpg", "png", "gif"));
        int ret = fc.showOpenDialog(this);
        if (ret == JFileChooser.APPROVE_OPTION) {
            this.pictureList = fc.getAbsolutePathsRecursively();
            this.pictureIndex = (this.pictureList.length > 0) ? 0 : -1;
        }
    }

    private void showCurrentPicture() {
        int i = this.pictureIndex;
        if (i >= 0 && i < pictureList.length) {
            String filename = this.pictureList[i];
            this.view.load(filename);
            setStatus(String.format("[%d/%d] %s", i + 1, this.pictureList.length, filename));
        } else {
            this.view.unload();
            setStatus("没有加载图片");
        }
        // 更新按钮状态
        boolean[] enabled = {true, i >= 0, i >= 0, i >= 0, true};
        setToolBarComponentsEnabled(enabled);
    }
}