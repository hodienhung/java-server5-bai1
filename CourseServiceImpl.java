@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper; // Hoặc dùng constructor/builder tùy dự án

    @Override
    public Page<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        // 1. Safety check cho page
        if (page < 0) {
            page = 0;
        }

        // 2. Kiểm tra sortBy, nếu rỗng/null thì mặc định theo "id"
        String sortField = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy;

        // 3. Tạo đối tượng Sort và Pageable
        Sort sort = Sort.by(direction, sortField);
        Pageable pageable = PageRequest.of(page, size, sort);

        // 4. Lấy dữ liệu từ DB
        Page<Course> coursePage = courseRepository.findAll(pageable);

        // 5. Map Page<Course> sang Page<CourseResponse>
        return coursePage.map(courseMapper::toCourseResponse);
    }
}
