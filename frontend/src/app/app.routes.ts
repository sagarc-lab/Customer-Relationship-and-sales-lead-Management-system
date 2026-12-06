import { Routes } from '@angular/router';
import { DashboardComponent } from './dashboard.component';
import { RecordsComponent } from './records.component';
export const routes: Routes = [
 { path: '', component: DashboardComponent },
 { path: ':resource', component: RecordsComponent },
 { path: '**', redirectTo: '' }
];
