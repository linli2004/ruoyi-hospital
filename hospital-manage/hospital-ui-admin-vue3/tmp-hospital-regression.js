const axios = require('axios');
const base = 'http://127.0.0.1:48080/admin-api';
const headers = { Authorization: 'Bearer test1', 'tenant-id': '1' };
const bases = [
  '/hospital/drug','/hospital/drug-inbound','/hospital/drug-outbound','/hospital/drug-scrap','/hospital/bed',
  '/hospital/inpatient-advice','/hospital/inpatient-course-record','/hospital/inpatient-drug-delivery','/hospital/inpatient-nursing-record','/hospital/inpatient-registration','/hospital/inpatient-settlement',
  '/hospital/inspection-apply','/hospital/inspection-item','/hospital/inspection-report',
  '/hospital/outpatient-charge','/hospital/outpatient-medical-record','/hospital/outpatient-prescription','/hospital/outpatient-prescription-item','/hospital/outpatient-registration',
  '/hospital/patient','/hospital/patient-follow','/hospital/supplier'
];
const calls = [];
for (const b of bases) {
  calls.push(['GET', `${b}/page?pageNo=1&pageSize=10`]);
  calls.push(['GET', `${b}/get?id=-1`]);
  calls.push(['DELETE', `${b}/delete?id=-1`]);
}
(async () => {
  const dist = {};
  const code500 = [];
  for (const [method, url] of calls) {
    try {
      const r = await axios({ method, url: base + url, headers, timeout: 20000 });
      const code = r && r.data && r.data.code !== undefined ? String(r.data.code) : 'null';
      dist[code] = (dist[code] || 0) + 1;
      if (code === '500') code500.push({ method, url, code });
    } catch (e) {
      const resp = e.response;
      if (resp) {
        const code = resp.data && resp.data.code !== undefined ? String(resp.data.code) : `HTTP_${resp.status}`;
        dist[code] = (dist[code] || 0) + 1;
        if (code === '500') code500.push({ method, url, code });
      } else {
        dist.EXCEPTION = (dist.EXCEPTION || 0) + 1;
        code500.push({ method, url, code: 'EXCEPTION' });
      }
    }
  }
  console.log('CODE_DISTRIBUTION=' + JSON.stringify(dist));
  console.log('TOTAL=' + calls.length);
  console.log('CODE500_COUNT=' + code500.length);
  if (code500.length > 0) console.log('CODE500_ENDPOINTS=' + JSON.stringify(code500));
})();
