package com.scm.services;



import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.helper.AppConstants;

@Service
public class ImageServiceImpl  implements ImageService{

    private Cloudinary cloudinary;

    // Constructor injection at the place of @Autowired

    public ImageServiceImpl(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override
    public String uplodeImage(MultipartFile contactimage,String filename) {

        // String FileName = UUID.randomUUID().toString();
        try{
            // Creating a blank array
        byte[] data=new byte[contactimage.getInputStream().available()];
            // Adding image data to array
            contactimage.getInputStream().read(data);   
            cloudinary.uploader().upload(data, ObjectUtils.asMap(
                "public_id", filename));

            return this.getUrlFromPublicId(filename);
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public String getUrlFromPublicId(String publicId){

        return cloudinary
            .url()
            .transformation(
                 new Transformation<>()
                //  .width(500)
                //  .height(500)
                //  .crop("fill")
                .width(AppConstants.CONTACT_IMAGE_WIDTH)
                .height(AppConstants.CONTACT_IMAGE_HEIGHT)
                .crop(AppConstants.CONTACT_IMAGE_CROP)
            )
            .generate(publicId);
    }

}
