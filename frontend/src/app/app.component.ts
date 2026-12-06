import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
@Component({selector:'app-root',standalone:true,imports:[RouterLink,RouterOutlet],template:`
<div class="shell">
 <aside class="sidebar"><div class="brand">◈ SalesFlow <small>CRM WORKSPACE</small></div>
 <a routerLink="/">▦ &nbsp; Dashboard</a>
 <div class="nav-label">WORKSPACE</div>
 <a routerLink="/companies">▣ &nbsp; Companies</a><a routerLink="/contacts">◎ &nbsp; Contacts</a>
 <a routerLink="/leads">♧ &nbsp; Leads</a><a routerLink="/activities">◷ &nbsp; Activities</a>
 <a routerLink="/opportunities">◇ &nbsp; Opportunities</a>
 <div class="sidebar-foot">Customer relationship<br>and sales management</div></aside>
 <main class="main"><header><div><span class="eyebrow">SALES OPERATIONS</span><h2>Customer Relationship Management</h2></div><span class="avatar">CRM</span></header><router-outlet /></main>
</div>`})
export class AppComponent {}
