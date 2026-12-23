import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import PeopleView from '@/views/people/PeopleView.vue'
import MeetTheTeamView from '@/views/team/MeetTheTeamView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/people',
      name: 'people',
      component: PeopleView
    },
    {
      path: '/team',
      name: 'meet-the-team',
      component: MeetTheTeamView
    }
  ]
})

export default router