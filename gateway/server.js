const http=require("http");
const fs=require("fs");
const express=require("express") 
const app=express();
const port=8000;
const path=require("path")
const html="web-ui/index.html";

app.get("/api/register",async (req,res)=>{
  try{
    const result=await fetch("http://localhost:8081/api/register");
    const data=await  result.json();
    res.status(result.status).json(data);
  }
  catch{
    res.status(503).json({error:"port unavailabele"})
  }
})
app.listen(8000);