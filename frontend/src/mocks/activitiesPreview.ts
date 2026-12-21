import type ActivityDto from '@/models/ActivityDto'

// Fictional local-only examples for previewing the activities page.
// These are not real event data and are not used in production builds.
const activitiesPreview: ActivityDto[] = [
  {
    id: 1,
    title: 'Atividade 1',
    description: 'Descrição de exemplo para visualizar o resumo e os detalhes da atividade.',
    startDateTime: '2027-04-19T09:00:00+01:00',
    endDateTime: '2027-04-19T10:00:00+01:00',
    location: 'Local a definir',
    speakers: [
      {
        id: 1,
        name: 'Orador/a 1',
        photoUrl: null,
        description: 'Descrição profissional de exemplo, a substituir pela informação real.'
      },
      {
        id: 2,
        name: 'Orador/a 2',
        photoUrl: null,
        description: 'Segunda descrição de exemplo para mostrar vários oradores.'
      }
    ]
  },
  {
    id: 2,
    title: 'Atividade 2',
    description: 'Outra descrição de exemplo para mostrar o conteúdo dentro de cada dropdown.',
    startDateTime: '2027-04-19T11:00:00+01:00',
    endDateTime: '2027-04-19T12:30:00+01:00',
    location: 'Local a definir',
    speakers: [
      {
        id: 3,
        name: 'Orador/a 3',
        photoUrl: null,
        description: 'Descrição de exemplo do orador/a 3.'
      }
    ]
  },
  {
    id: 3,
    title: 'Atividade 3',
    description: 'Descrição de exemplo da atividade 3.',
    startDateTime: '2027-04-20T10:00:00+01:00',
    endDateTime: '2027-04-20T11:00:00+01:00',
    location: 'Local a definir',
    speakers: [
      {
        id: 4,
        name: 'Orador/a 4',
        photoUrl: null,
        description: 'Descrição de exemplo do orador/a 4.'
      }
    ]
  },
  {
    id: 4,
    title: 'Atividade 4',
    description: 'Descrição de exemplo da atividade 4.',
    startDateTime: '2027-04-21T14:00:00+01:00',
    endDateTime: '2027-04-21T15:00:00+01:00',
    location: 'Local a definir',
    speakers: [
      {
        id: 5,
        name: 'Orador/a 5',
        photoUrl: null,
        description: 'Descrição de exemplo do orador/a 5.'
      }
    ]
  },
  {
    id: 5,
    title: 'Atividade 5',
    description: 'Descrição de exemplo da atividade 5.',
    startDateTime: '2027-04-22T16:00:00+01:00',
    endDateTime: '2027-04-22T17:00:00+01:00',
    location: 'Local a definir',
    speakers: [
      {
        id: 6,
        name: 'Orador/a 6',
        photoUrl: null,
        description: 'Descrição de exemplo do orador/a 6.'
      }
    ]
  }
]

export default activitiesPreview
