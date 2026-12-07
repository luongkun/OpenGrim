__int64 *__fastcall sub_46EF35C03660(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)())
{
  __int64 *result; // rax
  __int64 v40; // rdx
  __int64 v41; // rsi
  void *v42; // [rsp+168h] [rbp+20h] BYREF

  result = a2;
  v40 = *a3;
  if ( *a3 != 0 )
  {
    v41 = *result;
    if ( *result != 0 )
    {
      v42 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF37CF2AF0;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF37CF39C0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF37CF4930;
      a13 = &unk_46EF43E33B0B;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF37CF5890;
      a16 = &unk_46EF43E33B0E;
      a17 = &unk_46EF43E2EF60;
      a18 = sub_46EF37CF5990;
      a19 = &unk_46EF43E33B11;
      a20 = &unk_46EF43E2E564;
      a21 = sub_46EF37CF5A90;
      a22 = &unk_46EF43E33B14;
      a23 = &unk_46EF43E2E564;
      a24 = sub_46EF37CF5B90;
      a25 = &unk_46EF43E33B17;
      a26 = &unk_46EF43E31C24;
      a27 = sub_46EF37CF5C90;
      a28 = &unk_46EF43E33B1A;
      a29 = &unk_46EF43E2EF60;
      a30 = sub_46EF37CF5D90;
      a31 = &unk_46EF43E33B1D;
      a32 = &unk_46EF43E2E564;
      a33 = sub_46EF37CF5E90;
      a34 = &unk_46EF43E33B20;
      a35 = &unk_46EF43E31C24;
      a36 = sub_46EF37CF5F90;
      a37 = &unk_46EF43E33B23;
      a38 = &unk_46EF43E2EF60;
      a39 = sub_46EF37CF6090;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v41 + 1720LL))(
                            v41,
                            v40,
                            &v42,
                            12);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v41 + 1824LL))(v41);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v41 + 128LL))(v41);
      }
    }
  }
  return result;
}
