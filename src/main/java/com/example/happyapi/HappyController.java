package com.example.happyapi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HappyController {
//    @GetMapping("/display")
//    public String display(){
//        return "<html><body><img src=https://media.tenor.com/iNVNyV11_60AAAAM/welcome.gif> <br><br>Welcome to Happy API<br><br><img src=https://media.tenor.com/bFbcYU_pi7MAAAAM/dance-funny.gif></html></body>";
//    }@GetMapping("/displaywithname/{name}")
//    public String displaywithname(@PathVariable String name){
//        return "<html><body><center><h1>Welcome to "+name+" World....!!!!....</h1><img src=https://cdn.pixabay.com/animation/2023/08/17/08/52/08-52-05-104__480.png><img src=https://media.tenor.com/iNVNyV11_60AAAAM/welcome.gif> </center></html></body>";
//    }
//    @GetMapping("/myarmstrongchecker/{num}")
//    public String Armstrong(@PathVariable int num){
//        int temp=num;
//        int sum=0;
//        while (num>0) {
//            int d=num%10;
//            sum = sum+d*d*d;
//            num = num/10;
//        }
//        if(temp==sum) {
//            return"<h1>It is the <marque>ArmStrong Number</marque></h1>";
//        }
//        return "<h1>It is not a ArmStrong Number</h1>";
//    }
//    @GetMapping("/allinone/{name}/{num}")
//    public String allinone(@PathVariable String name ,@PathVariable int num){
//        return "<html><body><img src=https://media.tenor.com/iNVNyV11_60AAAAM/welcome.gif><center><h1>Welcome to "+name+" World....!!!!....</h1>"+Armstrong(num)+" </center></html></body>";
//    }
//    @GetMapping("/printint/{n1}/{n2}/{n3}")
//    public Object sumint(@PathVariable float n1,@PathVariable float n2,@PathVariable float n3){
//        float sum=n1+n2+n3;
//        if(sum<100){
//            return sum;
//        }
//        return "Sum :"+n1+"+"+n2+"+"+n3;
//    } @GetMapping("/printstring/{n1}/{n2}/{n3}")
//    public String sumString(@PathVariable float n1,@PathVariable float n2,@PathVariable float n3){
//        float sum=n1+n2+n3;
//        if(sum<100){
//            return String.valueOf(sum);
//        }
//        return "Sum :"+n1+"+"+n2+"+"+n3;
//    }
//    //............METHOD 1...............
//    //profile details
//    //POST THE DETAILS USING THE POSTMAN
//    @PostMapping("/profile")
//    public welcomeprofilemodel details(@RequestBody welcomeprofilemodel detail){
//        return detail;
//    }
//    //.............Model 2...............
//    //GET end point returning sample data GETING FROM THE POSTMAN  TO BROWSER
//    @GetMapping("/mod2")
//    public model2 sampledata(){
//        model2 m= new model2();
//        m.setColor("Blue");
//        m.setName("Rajinikath");
//        return m;
//    }
//    //ENTER THE DATA IN POST MAN(SINGLE DATA)
//    @PostMapping("/model2")
//    public model2 details(@RequestBody model2 detail){
//        return detail;
//    }
//    //ADD MULTIPLE DATA  ONE BY ONE
    private List<model2> store =new ArrayList<>();
    @PostMapping("/mymodel2")
    public model2 newmodel(@RequestBody model2 detail){
        store.add(detail);
        return detail;
    }
//
//    //ADD MULTIPLE DATA  AT SAME TIME
//    @PostMapping("/mymodel2")
//    public List<model2> newmodel(@RequestBody List<model2> detail){
//         store.addAll(detail);
//         return detail;
//    }
    // GET THE DATA FROM THE POST MAN AND IT WIL REFLECT BOTH POST MAN AND THE BROWSER
    @GetMapping("/mymodel2")
    public List<model2> getAll(){
        return store;
    }

    //
    @PutMapping("/mymodel/{index}")
    public model2 update(@PathVariable int index,@RequestBody model2 data){
        if(index>=0 && index<store.size()){
            store.set(index,data);
            return data;
        }else{
            throw new RuntimeException("Invalid index");
        }
    }
 b97

}









