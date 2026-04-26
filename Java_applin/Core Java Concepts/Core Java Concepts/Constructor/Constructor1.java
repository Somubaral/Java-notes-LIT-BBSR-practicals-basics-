class Photo{
    static void Photo(){
        System.out.println("Photo() method...");
    }
    Photo(){
        System.out.println("Photo() Constructor...");
    }
    public static void main(String[] args){
        Photo();
        Photo.Photo();
        // Photo photo =new Photo();
        // photo.Photo();
        new Photo().Photo();



    }
}