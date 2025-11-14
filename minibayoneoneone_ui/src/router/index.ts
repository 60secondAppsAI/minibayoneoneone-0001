import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Users from '../components/Users.vue';
import Settings from '../components/Settings.vue';
import Pricing from '../components/Pricing.vue';
import Checkout from '../components/Checkout.vue';
import DeploymentServers from '../components/DeploymentServers.vue';
import Accounts from '../components/Accounts.vue';
import AccountDetail from '../components/AccountDetail.vue';
import MyDashboard from '../components/MyDashboard.vue';
import Customers from '../components/Customers.vue';
import CustomerDetail from '../components/CustomerDetail.vue';
import Transactions from '../components/Transactions.vue';
import TransactionDetail from '../components/TransactionDetail.vue';
import Plans from '../components/Plans.vue';
import PlanDetail from '../components/PlanDetail.vue';
import Events from '../components/Events.vue';
import EventDetail from '../components/EventDetail.vue';

const routes = [
  {
    path: '/',
    name: 'landing',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'dashboard',
    component: MyDashboard
  },
  {
    path: '/accounts',
    name: 'accounts',
    component: Accounts
  },
  {
    path: '/customers',
    name: 'customers',
    component: Customers
  },
  {
    path: '/customer/:id',
    name: 'customer-detail',
    component: CustomerDetail,
    props: true
  },
  {
    path: '/transactions',
    name: 'transactions',
    component: Transactions
  },
  {
    path: '/transaction/:id',
    name: 'transaction-detail',
    component: TransactionDetail,
    props: true
  },
  {
    path: '/plans',
    name: 'plans',
    component: Plans
  },
  {
    path: '/plan/:id',
    name: 'plan-detail',
    component: PlanDetail,
    props: true
  },
  {
    path: '/events',
    name: 'events',
    component: Events
  },
  {
    path: '/event/:id',
    name: 'event-detail',
    component: EventDetail,
    props: true
  },
  {
    path: '/signin',
    name: 'signin',
    component: SignIn
  },
  {
    path: '/users',
    name: 'users',
    component: Users,
    meta: { requiresAuth: true }
  },
  {
    path: '/account/:id',
    name: 'account-detail',
    component: AccountDetail,
    props: true
  },
  {
    path: '/settings',
    name: 'settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/pricing',
    name: 'pricing',
    component: Pricing
  },
  {
    path: '/checkout',
    name: 'checkout',
    component: Checkout
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

// Navigation guard for protected routes
router.beforeEach((to, from, next) => {
  const { isAuthenticated } = useAuth();
  
  // Redirect authenticated users to MyApps as default
  if (to.path === '/' && isAuthenticated.value) {
    next({ name: 'my-apps' });
    return;
  }
  
  // Redirect unauthenticated users from gallery to pricing
  if (to.name === 'gallery' && !isAuthenticated.value) {
    next({ name: 'pricing' });
    return;
  }
  
  if (to.meta.requiresAuth && !isAuthenticated.value) {
    next({ name: 'signin' });
  } else if (to.name === 'signin' && isAuthenticated.value) {
    next({ name: 'my-apps' });
  } else {
    next();
  }
});

export default router;