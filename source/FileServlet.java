import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;


public class FileServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public FileServlet() {
		super();
	}

	public void init() throws ServletException {
	}

	
	public void destroy() {
		super.destroy(); 
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		this.doPost(request, response);
	}
	
	//图片上传过程中的参数
	private Map<String, String> paramMap = null;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//设置post方式提交编码
		request.setCharacterEncoding("utf-8");
		//获取文件信息、初始化paramMap
		FileItem fileItem = getFileInfo(request);
		//是否需要手动裁剪		
		boolean needHand = Boolean.parseBoolean(paramMap.get("needHand"));
		if (needHand) { //手动裁剪
			System.out.println("------------- 手动裁剪 -----------------");
			int x = Float.valueOf(paramMap.get("x")).intValue();
			int y = Float.valueOf(paramMap.get("y")).intValue();
			int width = Float.valueOf(paramMap.get("width")).intValue();
			int height = Float.valueOf(paramMap.get("height")).intValue();
			
			CropInfo cropInfo = new CropInfo(x, y, width, height);
			String filePath = "d:\\" + fileItem.getName();
			cut(fileItem.getInputStream(), cropInfo, filePath);
		} else { //直接将前台裁剪好的图片保存
			System.out.println("------------- 自动保存 -----------------");
			String filePath = "d:\\" + fileItem.getName();
			write(fileItem.getInputStream(), filePath);
		}
		
		response.getWriter().write("success");
	}
	
	public FileItem getFileInfo(HttpServletRequest request) {
		boolean isMultipart = ServletFileUpload.isMultipartContent(request);
		if (isMultipart) {
			FileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload(factory);
			try {
				Iterator items = upload.parseRequest(request).iterator();
				paramMap = new HashMap<String, String>();
				while (items.hasNext()) {
					FileItem item = (FileItem) items.next();
					if(item.isFormField()) {
						paramMap.put(item.getFieldName(), item.getString());
					}
					if (!item.isFormField()) {
						return item;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	
	public void write(InputStream is, String filePath) {
		FileOutputStream fos = null;
		BufferedInputStream bis = null;
		BufferedOutputStream bos = null;
		try {
			File file = new File(filePath);
			fos = new FileOutputStream(file);
			bis = new BufferedInputStream(is);
			bos = new BufferedOutputStream(fos);
			byte[] buffer = new byte[1024];
			int temp = 0;
			while( -1 != (temp = bis.read(buffer)) ){
				bos.write(buffer, 0, temp);
			}
			bos.flush();
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (bos != null) {
					bos.close();
				}
				if (bis != null) {
					bis.close();
				}
				if (fos != null) {
					fos.close();
				}
				if (is != null) {
					is.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void cut(InputStream is, CropInfo cropInfo, String filePath) {
        ImageInputStream iis =null ;
        try{   
            /*
             * 返回包含所有当前已注册 ImageReader 的 Iterator，这些 ImageReader 
             * 声称能够解码指定格式。 参数：formatName - 包含非正式格式名称 .
             *（例如 "jpeg" 或 "tiff"）等 。 
             */
            Iterator<ImageReader> it = ImageIO.getImageReadersByFormatName("jpg");  
            ImageReader reader = it.next(); 
            //获取图片流 
            iis = ImageIO.createImageInputStream(is);
            /* 
             * <p>iis:读取源.true:只向前搜索 </p>.将它标记为 ‘只向前搜索’。
             * 此设置意味着包含在输入源中的图像将只按顺序读取，可能允许 reader
             *  避免缓存包含与以前已经读取的图像关联的数据的那些输入部分。
             */
            reader.setInput(iis,true) ;
            /* 
             * <p>描述如何对流进行解码的类<p>.用于指定如何在输入时从 Java Image I/O 
             * 框架的上下文中的流转换一幅图像或一组图像。用于特定图像格式的插件
             * 将从其 ImageReader 实现的 getDefaultReadParam 方法中返回 
             * ImageReadParam 的实例。  
             */
            ImageReadParam param = reader.getDefaultReadParam(); 
            /*
             * 图片裁剪区域。Rectangle 指定了坐标空间中的一个区域，通过 Rectangle 对象
             * 的左上顶点的坐标（x，y）、宽度和高度可以定义这个区域。 
             */ 
            Rectangle rect = new Rectangle(cropInfo.getX(), cropInfo.getY(), cropInfo.getWidth(), cropInfo.getHeight()); 
            //提供一个 BufferedImage，将其用作解码像素数据的目标。 
            param.setSourceRegion(rect); 
            /*
             * 使用所提供的 ImageReadParam 读取通过索引 imageIndex 指定的对象，并将
             * 它作为一个完整的 BufferedImage 返回。
             */
            BufferedImage bi = reader.read(0,param);                
            //保存新图片 
            ImageIO.write(bi, "jpg", new File(filePath));     
        } catch(Exception e) {
        	e.printStackTrace();
        } finally {
        	try{
        		if(is!=null)
        			is.close() ;       
        		if(iis!=null)
        			iis.close();  
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        } 
        
	}
	
	class CropInfo{
		private int x;
		private int y;
		private int width;
		private int height;
		
		public CropInfo(int x, int y, int width, int height) {
			this.x = x;
			this.y = y;
			this.width = width;
			this.height = height;
		}
		
		public int getX() {
			return x;
		}
		public void setX(int x) {
			this.x = x;
		}
		public int getY() {
			return y;
		}
		public void setY(int y) {
			this.y = y;
		}
		public int getWidth() {
			return width;
		}
		public void setWidth(int width) {
			this.width = width;
		}
		public int getHeight() {
			return height;
		}
		public void setHeight(int height) {
			this.height = height;
		}
	}
	
}
