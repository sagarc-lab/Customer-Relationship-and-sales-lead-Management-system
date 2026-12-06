import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ApiService } from './api.service';
@Component({standalone:true,imports:[CommonModule,RouterLink],template:`
<section class="welcome"><div><span class="eyebrow">OVERVIEW</span><h1>Good day, Sales Team</h1><p>Here is what's happening across your sales pipeline.</p></div><a class="primary" routerLink="/leads">＋ Add a lead</a></section>
<div class="stats"><article><span>Total companies</span><strong>{{counts.companies}}</strong><small>Registered accounts</small></article><article><span>Contacts</span><strong>{{counts.contacts}}</strong><small>People in your network</small></article><article><span>Active leads</span><strong>{{counts.leads}}</strong><small>Sales prospects</small></article><article><span>Opportunities</span><strong>{{counts.opportunities}}</strong><small>Potential deals</small></article></div>
<section class="panel"><div class="panel-head"><div><h3>Workspace modules</h3><p>Manage every part of your customer journey</p></div></div><div class="module-grid"><a *ngFor="let m of modules" [routerLink]="'/'+m.key" class="module"><span class="module-icon">{{m.icon}}</span><b>{{m.name}}</b><small>{{m.desc}}</small><span class="open">Open module →</span></a></div></section>
<section class="panel"><h3>Getting started</h3><ol><li>Create a company in the Companies module.</li><li>Add a contact and associate it with that company.</li><li>Register a lead, then schedule a follow-up activity.</li><li>Convert a qualified lead into an opportunity and update its stage.</li></ol></section>
`})
export class DashboardComponent implements OnInit {
 counts:any={companies:0,contacts:0,leads:0,opportunities:0};
 modules=[{key:'companies',name:'Companies',icon:'▣',desc:'Manage business accounts'},{key:'contacts',name:'Contacts',icon:'◎',desc:'Maintain people and details'},{key:'leads',name:'Leads',icon:'♧',desc:'Capture and qualify prospects'},{key:'activities',name:'Activities',icon:'◷',desc:'Plan calls and follow-ups'},{key:'opportunities',name:'Opportunities',icon:'◇',desc:'Track deals and pipeline'}];
 constructor(private api:ApiService){}
 ngOnInit(){for(const k of Object.keys(this.counts)){this.api.list(k).subscribe({next:r=>this.counts[k]=r.length,error:()=>this.counts[k]=0});}}
}
