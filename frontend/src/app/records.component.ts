import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
@Component({standalone:true,imports:[CommonModule,FormsModule],template:`
<section class="welcome"><div><span class="eyebrow">DATA MANAGEMENT</span><h1>{{title}}</h1><p>Create, search, update and manage {{title.toLowerCase()}}.</p></div><button class="primary" (click)="newRecord()">＋ Add {{singular}}</button></section>
<section class="panel" *ngIf="editing"><div class="panel-head"><div><h3>{{form[idKey]?'Edit':'New'}} {{singular}}</h3><p>Complete the required fields and save.</p></div><button class="muted" (click)="editing=false">Close</button></div>
<div class="form-grid">
<label *ngFor="let f of fields">{{f.label}} <input [(ngModel)]="form[f.key]" [type]="f.type||'text'" [placeholder]="f.placeholder||f.label" [required]="f.required||false"></label>
</div><div class="actions"><button class="primary" (click)="save()">Save {{singular}}</button><button class="muted" (click)="editing=false">Cancel</button></div>
</section>
<section class="panel"><div class="toolbar"><input class="search" [(ngModel)]="search" placeholder="Search records..."><span class="count">{{filtered.length}} records</span></div>
<div class="table-wrap"><table><thead><tr><th *ngFor="let c of columns">{{c.label}}</th><th>Actions</th></tr></thead><tbody><tr *ngFor="let row of filtered"><td *ngFor="let c of columns">{{display(row,c.key)}}</td><td class="row-actions"><button class="small" (click)="edit(row)">Edit</button><button class="small danger" (click)="delete(row)">Delete</button></td></tr><tr *ngIf="!filtered.length"><td [attr.colspan]="columns.length+1" class="empty">No records found. Add your first {{singular}}.</td></tr></tbody></table></div></section>
`})
export class RecordsComponent implements OnInit {
 resource='companies'; title='Companies'; singular='company'; idKey='companyId'; fields:any[]=[]; columns:any[]=[]; rows:any[]=[]; search=''; editing=false; form:any={};
 configs:any={
 companies:{title:'Companies',singular:'company',id:'companyId',fields:[['companyName','Company name',true],['industry','Industry'],['website','Website'],['city','City'],['phone','Phone'],['status','Status']],columns:[['companyId','ID'],['companyName','Company'],['industry','Industry'],['city','City'],['phone','Phone'],['status','Status']]},
 contacts:{title:'Contacts',singular:'contact',id:'contactId',fields:[['company.companyId','Company ID',true],['firstName','First name',true],['lastName','Last name',true],['designation','Designation'],['email','Email',true,'email'],['phone','Phone']],columns:[['contactId','ID'],['firstName','First name'],['lastName','Last name'],['email','Email'],['designation','Designation'],['company.companyName','Company']]},
 leads:{title:'Leads',singular:'lead',id:'leadId',fields:[['leadSource','Lead source'],['company.companyId','Company ID',true],['contact.contactId','Contact ID'],['assignedTo','Assigned to'],['createdDate','Created date',true,'date'],['status','Status',true],['rating','Rating'],['notes','Notes']],columns:[['leadId','ID'],['leadSource','Source'],['company.companyName','Company'],['assignedTo','Assigned to'],['createdDate','Created'],['status','Status'],['rating','Rating']]},
 activities:{title:'Activities',singular:'activity',id:'activityId',fields:[['lead.leadId','Lead ID',true],['activityType','Activity type',true],['subject','Subject',true],['dueDate','Due date',false,'date'],['completedDate','Completed date',false,'date'],['outcome','Outcome'],['notes','Notes']],columns:[['activityId','ID'],['lead.leadId','Lead ID'],['activityType','Type'],['subject','Subject'],['dueDate','Due date'],['completedDate','Completed'],['outcome','Outcome']]},
 opportunities:{title:'Opportunities',singular:'opportunity',id:'opportunityId',fields:[['lead.leadId','Lead ID',true],['opportunityName','Opportunity name',true],['estimatedValue','Estimated value',true,'number'],['expectedCloseDate','Expected close date',false,'date'],['stage','Stage',true],['probability','Probability (%)',false,'number']],columns:[['opportunityId','ID'],['opportunityName','Opportunity'],['lead.leadId','Lead ID'],['estimatedValue','Value'],['expectedCloseDate','Close date'],['stage','Stage'],['probability','Probability']]}
 };
 constructor(private route:ActivatedRoute,private api:ApiService){}
 ngOnInit(){this.route.paramMap.subscribe(p=>{this.resource=p.get('resource')||'companies';const c=this.configs[this.resource];if(!c){this.resource='companies';}this.applyConfig();this.load();});}
 applyConfig(){const c=this.configs[this.resource];this.title=c.title;this.singular=c.singular;this.idKey=c.id;this.fields=c.fields.map((x:any)=>({key:x[0],label:x[1],required:!!x[2],type:x[3]||'text'}));this.columns=c.columns.map((x:any)=>({key:x[0],label:x[1]}));}
 load(){this.api.list(this.resource).subscribe({next:r=>this.rows=r,error:e=>alert('Could not load data. Check that the Spring Boot backend and MySQL are running. '+(e.error?.message||''))});}
 get filtered(){const q=this.search.toLowerCase();return this.rows.filter(r=>JSON.stringify(r).toLowerCase().includes(q));}
 display(row:any,path:string){return path.split('.').reduce((v,k)=>v?.[k],row)??'—';}
 newRecord(){this.form={};if(this.resource==='leads')this.form.createdDate=new Date().toISOString().slice(0,10);this.editing=true;}
 edit(row:any){this.form=JSON.parse(JSON.stringify(row));for(const f of this.fields){if(f.key.includes('.')){const parts=f.key.split('.');this.form[f.key]=this.form[parts[0]]?.[parts[1]]??'';}}this.editing=true;}
 payload(){const out:any={};for(const f of this.fields){const p=f.key.split('.');if(p.length===1)out[p[0]]=this.form[p[0]];else out[p[0]]={[p[1]]:this.form[f.key]};}return out;}
 save(){for(const f of this.fields){if(f.required&&!this.getValue(this.form,f.key)){alert(f.label+' is required');return;}}
 const id=this.form[this.idKey];this.api.save(this.resource,this.payload(),id).subscribe({next:()=>{this.editing=false;this.load();},error:e=>alert('Save failed: '+(e.error?.message||'Check required fields and related IDs.'))});}
 getValue(o:any,p:string){return p.split('.').reduce((v,k)=>v?.[k],o);}
 delete(row:any){if(!confirm('Delete this record? Records referenced by other records cannot be deleted.'))return;this.api.remove(this.resource,row[this.idKey]).subscribe({next:()=>this.load(),error:e=>alert('Delete failed: '+(e.error?.message||'This record may be linked to another record.'))});}
}
