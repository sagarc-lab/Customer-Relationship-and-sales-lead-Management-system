import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({providedIn:'root'})
export class ApiService {
 private base='http://localhost:8080/api';
 constructor(private http:HttpClient){}
 list(resource:string):Observable<any[]>{return this.http.get<any[]>(`${this.base}/${resource}`);}
 save(resource:string, value:any, id?:number):Observable<any>{return id?this.http.put(`${this.base}/${resource}/${id}`,value):this.http.post(`${this.base}/${resource}`,value);}
 remove(resource:string,id:number):Observable<any>{return this.http.delete(`${this.base}/${resource}/${id}`);}
}
