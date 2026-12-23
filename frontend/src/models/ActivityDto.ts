export interface ActivitySpeakerDto {
  id: number
  name: string
  photoUrl?: string | null
  description: string
}

// Contract expected from GET /activities. Keep this aligned with ActivityDto.java.
export default interface ActivityDto {
  id: number
  title: string
  description: string
  startDateTime: string
  endDateTime?: string | null
  location?: string | null
  speakers: ActivitySpeakerDto[]
}
