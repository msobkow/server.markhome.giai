
// Description: Java 25 in-memory RAM DbIO implementation for SecSession.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamSecSessionTable in-memory RAM DbIO implementation
 *	for SecSession.
 */
public class GiKbRamSecSessionTable
	implements IGiKbSecSessionTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffSecSession > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffSecSession >();
	private Map< GiKbBuffSecSessionBySecUserIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >> dictBySecUserIdx
		= new HashMap< GiKbBuffSecSessionBySecUserIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >>();
	private Map< GiKbBuffSecSessionBySecDevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >> dictBySecDevIdx
		= new HashMap< GiKbBuffSecSessionBySecDevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >>();
	private Map< GiKbBuffSecSessionByStartIdxKey,
			GiKbBuffSecSession > dictByStartIdx
		= new HashMap< GiKbBuffSecSessionByStartIdxKey,
			GiKbBuffSecSession >();
	private Map< GiKbBuffSecSessionByFinishIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >> dictByFinishIdx
		= new HashMap< GiKbBuffSecSessionByFinishIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >>();
	private Map< GiKbBuffSecSessionBySecProxyIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >> dictBySecProxyIdx
		= new HashMap< GiKbBuffSecSessionBySecProxyIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecSession >>();

	public GiKbRamSecSessionTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecSession ensureRec(IGiKbSecSession rec) {
		return (((GiKbBuffSecSessionFactoryService)(schema.getGiKbBuffFactory().getFactorySecSession())).ensureRec(rec));
	}

	@Override
	public IGiKbSecSession createSecSession( IGiKbAuthorization Authorization,
		IGiKbSecSession iBuff )
	{
		final String S_ProcName = "createSecSession";
		
		GiKbBuffSecSession Buff = (GiKbBuffSecSession)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextSecSessionIdGen();
		Buff.setRequiredSecSessionId( pkey );
		GiKbBuffSecSessionBySecUserIdxKey keySecUserIdx = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();
		keySecUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffSecSessionBySecDevIdxKey keySecDevIdx = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();
		keySecDevIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		keySecDevIdx.setOptionalSecDevName( Buff.getOptionalSecDevName() );

		GiKbBuffSecSessionByStartIdxKey keyStartIdx = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();
		keyStartIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		keyStartIdx.setRequiredStart( Buff.getRequiredStart() );

		GiKbBuffSecSessionByFinishIdxKey keyFinishIdx = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();
		keyFinishIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		keyFinishIdx.setOptionalFinish( Buff.getOptionalFinish() );

		GiKbBuffSecSessionBySecProxyIdxKey keySecProxyIdx = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();
		keySecProxyIdx.setOptionalSecProxyId( Buff.getOptionalSecProxyId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByStartIdx.containsKey( keyStartIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SessionStartIdx",
				"SessionStartIdx",
				keyStartIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecSessionUser",
						"SecSessionUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecUserIdx;
		if( dictBySecUserIdx.containsKey( keySecUserIdx ) ) {
			subdictSecUserIdx = dictBySecUserIdx.get( keySecUserIdx );
		}
		else {
			subdictSecUserIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecUserIdx.put( keySecUserIdx, subdictSecUserIdx );
		}
		subdictSecUserIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecDevIdx;
		if( dictBySecDevIdx.containsKey( keySecDevIdx ) ) {
			subdictSecDevIdx = dictBySecDevIdx.get( keySecDevIdx );
		}
		else {
			subdictSecDevIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecDevIdx.put( keySecDevIdx, subdictSecDevIdx );
		}
		subdictSecDevIdx.put( pkey, Buff );

		dictByStartIdx.put( keyStartIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictFinishIdx;
		if( dictByFinishIdx.containsKey( keyFinishIdx ) ) {
			subdictFinishIdx = dictByFinishIdx.get( keyFinishIdx );
		}
		else {
			subdictFinishIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictByFinishIdx.put( keyFinishIdx, subdictFinishIdx );
		}
		subdictFinishIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecProxyIdx;
		if( dictBySecProxyIdx.containsKey( keySecProxyIdx ) ) {
			subdictSecProxyIdx = dictBySecProxyIdx.get( keySecProxyIdx );
		}
		else {
			subdictSecProxyIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecProxyIdx.put( keySecProxyIdx, subdictSecProxyIdx );
		}
		subdictSecProxyIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecSession.CLASS_CODE) {
				GiKbBuffSecSession retbuff = ((GiKbBuffSecSession)(schema.getGiKbBuffFactory().getFactorySecSession().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecSession readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerived";
		IGiKbSecSession buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecSession.lockDerived";
		IGiKbSecSession buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecSession.readAllDerived";
		IGiKbSecSession[] retList = new IGiKbSecSession[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecSession > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecSession[] readDerivedBySecUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedBySecUserIdx";
		GiKbBuffSecSessionBySecUserIdxKey key = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();

		key.setRequiredSecUserId( SecUserId );
		IGiKbSecSession[] recArray;
		if( dictBySecUserIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecUserIdx
				= dictBySecUserIdx.get( key );
			recArray = new IGiKbSecSession[ subdictSecUserIdx.size() ];
			Iterator< GiKbBuffSecSession > iter = subdictSecUserIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecUserIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecUserIdx.put( key, subdictSecUserIdx );
			recArray = new IGiKbSecSession[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecSession[] readDerivedBySecDevIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String SecDevName )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedBySecDevIdx";
		GiKbBuffSecSessionBySecDevIdxKey key = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();

		key.setRequiredSecUserId( SecUserId );
		key.setOptionalSecDevName( SecDevName );
		IGiKbSecSession[] recArray;
		if( dictBySecDevIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecDevIdx
				= dictBySecDevIdx.get( key );
			recArray = new IGiKbSecSession[ subdictSecDevIdx.size() ];
			Iterator< GiKbBuffSecSession > iter = subdictSecDevIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecDevIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecDevIdx.put( key, subdictSecDevIdx );
			recArray = new IGiKbSecSession[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecSession readDerivedByStartIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		LocalDateTime Start )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedByStartIdx";
		GiKbBuffSecSessionByStartIdxKey key = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();

		key.setRequiredSecUserId( SecUserId );
		key.setRequiredStart( Start );
		IGiKbSecSession buff;
		if( dictByStartIdx.containsKey( key ) ) {
			buff = dictByStartIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession[] readDerivedByFinishIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		LocalDateTime Finish )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedByFinishIdx";
		GiKbBuffSecSessionByFinishIdxKey key = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();

		key.setRequiredSecUserId( SecUserId );
		key.setOptionalFinish( Finish );
		IGiKbSecSession[] recArray;
		if( dictByFinishIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictFinishIdx
				= dictByFinishIdx.get( key );
			recArray = new IGiKbSecSession[ subdictFinishIdx.size() ];
			Iterator< GiKbBuffSecSession > iter = subdictFinishIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictFinishIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictByFinishIdx.put( key, subdictFinishIdx );
			recArray = new IGiKbSecSession[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecSession[] readDerivedBySecProxyIdx( IGiKbAuthorization Authorization,
		UUID SecProxyId )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedBySecProxyIdx";
		GiKbBuffSecSessionBySecProxyIdxKey key = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();

		key.setOptionalSecProxyId( SecProxyId );
		IGiKbSecSession[] recArray;
		if( dictBySecProxyIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecProxyIdx
				= dictBySecProxyIdx.get( key );
			recArray = new IGiKbSecSession[ subdictSecProxyIdx.size() ];
			Iterator< GiKbBuffSecSession > iter = subdictSecProxyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdictSecProxyIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecProxyIdx.put( key, subdictSecProxyIdx );
			recArray = new IGiKbSecSession[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecSession readDerivedByIdIdx( IGiKbAuthorization Authorization,
		UUID SecSessionId )
	{
		final String S_ProcName = "GiKbRamSecSession.readDerivedByIdIdx() ";
		IGiKbSecSession buff;
		if( dictByPKey.containsKey( SecSessionId ) ) {
			buff = dictByPKey.get( SecSessionId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecSession.readRec";
		IGiKbSecSession buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecSession.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecSession buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecSession.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecSession[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecSession.readAllRec";
		IGiKbSecSession buff;
		ArrayList<IGiKbSecSession> filteredList = new ArrayList<IGiKbSecSession>();
		IGiKbSecSession[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecSession[0] ) );
	}

	@Override
	public IGiKbSecSession readRecByIdIdx( IGiKbAuthorization Authorization,
		UUID SecSessionId )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecByIdIdx() ";
		IGiKbSecSession buff = readDerivedByIdIdx( Authorization,
			SecSessionId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
			return( (IGiKbSecSession)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecSession[] readRecBySecUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecBySecUserIdx() ";
		IGiKbSecSession buff;
		ArrayList<IGiKbSecSession> filteredList = new ArrayList<IGiKbSecSession>();
		IGiKbSecSession[] buffList = readDerivedBySecUserIdx( Authorization,
			SecUserId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecSession)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecSession[0] ) );
	}

	@Override
	public IGiKbSecSession[] readRecBySecDevIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String SecDevName )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecBySecDevIdx() ";
		IGiKbSecSession buff;
		ArrayList<IGiKbSecSession> filteredList = new ArrayList<IGiKbSecSession>();
		IGiKbSecSession[] buffList = readDerivedBySecDevIdx( Authorization,
			SecUserId,
			SecDevName );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecSession)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecSession[0] ) );
	}

	@Override
	public IGiKbSecSession readRecByStartIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		LocalDateTime Start )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecByStartIdx() ";
		IGiKbSecSession buff = readDerivedByStartIdx( Authorization,
			SecUserId,
			Start );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
			return( (IGiKbSecSession)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecSession[] readRecByFinishIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		LocalDateTime Finish )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecByFinishIdx() ";
		IGiKbSecSession buff;
		ArrayList<IGiKbSecSession> filteredList = new ArrayList<IGiKbSecSession>();
		IGiKbSecSession[] buffList = readDerivedByFinishIdx( Authorization,
			SecUserId,
			Finish );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecSession)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecSession[0] ) );
	}

	@Override
	public IGiKbSecSession[] readRecBySecProxyIdx( IGiKbAuthorization Authorization,
		UUID SecProxyId )
	{
		final String S_ProcName = "GiKbRamSecSession.readRecBySecProxyIdx() ";
		IGiKbSecSession buff;
		ArrayList<IGiKbSecSession> filteredList = new ArrayList<IGiKbSecSession>();
		IGiKbSecSession[] buffList = readDerivedBySecProxyIdx( Authorization,
			SecProxyId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecSession.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecSession)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecSession[0] ) );
	}

	public IGiKbSecSession updateSecSession( IGiKbAuthorization Authorization,
		IGiKbSecSession iBuff )
	{
		GiKbBuffSecSession Buff = (GiKbBuffSecSession)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffSecSession existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecSession",
				"Existing record not found",
				"Existing record not found",
				"SecSession",
				"SecSession",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecSession",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecSessionBySecUserIdxKey existingKeySecUserIdx = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();
		existingKeySecUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecSessionBySecUserIdxKey newKeySecUserIdx = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();
		newKeySecUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffSecSessionBySecDevIdxKey existingKeySecDevIdx = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();
		existingKeySecDevIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		existingKeySecDevIdx.setOptionalSecDevName( existing.getOptionalSecDevName() );

		GiKbBuffSecSessionBySecDevIdxKey newKeySecDevIdx = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();
		newKeySecDevIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		newKeySecDevIdx.setOptionalSecDevName( Buff.getOptionalSecDevName() );

		GiKbBuffSecSessionByStartIdxKey existingKeyStartIdx = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();
		existingKeyStartIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		existingKeyStartIdx.setRequiredStart( existing.getRequiredStart() );

		GiKbBuffSecSessionByStartIdxKey newKeyStartIdx = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();
		newKeyStartIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		newKeyStartIdx.setRequiredStart( Buff.getRequiredStart() );

		GiKbBuffSecSessionByFinishIdxKey existingKeyFinishIdx = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();
		existingKeyFinishIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		existingKeyFinishIdx.setOptionalFinish( existing.getOptionalFinish() );

		GiKbBuffSecSessionByFinishIdxKey newKeyFinishIdx = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();
		newKeyFinishIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		newKeyFinishIdx.setOptionalFinish( Buff.getOptionalFinish() );

		GiKbBuffSecSessionBySecProxyIdxKey existingKeySecProxyIdx = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();
		existingKeySecProxyIdx.setOptionalSecProxyId( existing.getOptionalSecProxyId() );

		GiKbBuffSecSessionBySecProxyIdxKey newKeySecProxyIdx = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();
		newKeySecProxyIdx.setOptionalSecProxyId( Buff.getOptionalSecProxyId() );

		// Check unique indexes

		if( ! existingKeyStartIdx.equals( newKeyStartIdx ) ) {
			if( dictByStartIdx.containsKey( newKeyStartIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecSession",
					"SessionStartIdx",
					"SessionStartIdx",
					newKeyStartIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecSession",
						"Container",
						"Container",
						"SecSessionUser",
						"SecSessionUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictBySecUserIdx.get( existingKeySecUserIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySecUserIdx.containsKey( newKeySecUserIdx ) ) {
			subdict = dictBySecUserIdx.get( newKeySecUserIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecUserIdx.put( newKeySecUserIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySecDevIdx.get( existingKeySecDevIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySecDevIdx.containsKey( newKeySecDevIdx ) ) {
			subdict = dictBySecDevIdx.get( newKeySecDevIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecDevIdx.put( newKeySecDevIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByStartIdx.remove( existingKeyStartIdx );
		dictByStartIdx.put( newKeyStartIdx, Buff );

		subdict = dictByFinishIdx.get( existingKeyFinishIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByFinishIdx.containsKey( newKeyFinishIdx ) ) {
			subdict = dictByFinishIdx.get( newKeyFinishIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictByFinishIdx.put( newKeyFinishIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySecProxyIdx.get( existingKeySecProxyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySecProxyIdx.containsKey( newKeySecProxyIdx ) ) {
			subdict = dictBySecProxyIdx.get( newKeySecProxyIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecSession >();
			dictBySecProxyIdx.put( newKeySecProxyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecSession( IGiKbAuthorization Authorization,
		IGiKbSecSession iBuff )
	{
		final String S_ProcName = "GiKbRamSecSessionTable.deleteSecSession() ";
		GiKbBuffSecSession Buff = (GiKbBuffSecSession)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffSecSession existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecSession",
				pkey );
		}
		GiKbBuffSecSessionBySecUserIdxKey keySecUserIdx = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();
		keySecUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecSessionBySecDevIdxKey keySecDevIdx = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();
		keySecDevIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		keySecDevIdx.setOptionalSecDevName( existing.getOptionalSecDevName() );

		GiKbBuffSecSessionByStartIdxKey keyStartIdx = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();
		keyStartIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		keyStartIdx.setRequiredStart( existing.getRequiredStart() );

		GiKbBuffSecSessionByFinishIdxKey keyFinishIdx = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();
		keyFinishIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		keyFinishIdx.setOptionalFinish( existing.getOptionalFinish() );

		GiKbBuffSecSessionBySecProxyIdxKey keySecProxyIdx = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();
		keySecProxyIdx.setOptionalSecProxyId( existing.getOptionalSecProxyId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecSession > subdict;

		dictByPKey.remove( pkey );

		subdict = dictBySecUserIdx.get( keySecUserIdx );
		subdict.remove( pkey );

		subdict = dictBySecDevIdx.get( keySecDevIdx );
		subdict.remove( pkey );

		dictByStartIdx.remove( keyStartIdx );

		subdict = dictByFinishIdx.get( keyFinishIdx );
		subdict.remove( pkey );

		subdict = dictBySecProxyIdx.get( keySecProxyIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecSessionByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecSession cur;
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSessionBySecUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		GiKbBuffSecSessionBySecUserIdxKey key = (GiKbBuffSecSessionBySecUserIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecUserIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		deleteSecSessionBySecUserIdx( Authorization, key );
	}

	@Override
	public void deleteSecSessionBySecUserIdx( IGiKbAuthorization Authorization,
		IGiKbSecSessionBySecUserIdxKey argKey )
	{
		GiKbBuffSecSession cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSessionBySecDevIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argSecDevName )
	{
		GiKbBuffSecSessionBySecDevIdxKey key = (GiKbBuffSecSessionBySecDevIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecDevIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		key.setOptionalSecDevName( argSecDevName );
		deleteSecSessionBySecDevIdx( Authorization, key );
	}

	@Override
	public void deleteSecSessionBySecDevIdx( IGiKbAuthorization Authorization,
		IGiKbSecSessionBySecDevIdxKey argKey )
	{
		GiKbBuffSecSession cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( argKey.getOptionalSecDevName() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSessionByStartIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		LocalDateTime argStart )
	{
		GiKbBuffSecSessionByStartIdxKey key = (GiKbBuffSecSessionByStartIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByStartIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		key.setRequiredStart( argStart );
		deleteSecSessionByStartIdx( Authorization, key );
	}

	@Override
	public void deleteSecSessionByStartIdx( IGiKbAuthorization Authorization,
		IGiKbSecSessionByStartIdxKey argKey )
	{
		GiKbBuffSecSession cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSessionByFinishIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		LocalDateTime argFinish )
	{
		GiKbBuffSecSessionByFinishIdxKey key = (GiKbBuffSecSessionByFinishIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newByFinishIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		key.setOptionalFinish( argFinish );
		deleteSecSessionByFinishIdx( Authorization, key );
	}

	@Override
	public void deleteSecSessionByFinishIdx( IGiKbAuthorization Authorization,
		IGiKbSecSessionByFinishIdxKey argKey )
	{
		GiKbBuffSecSession cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( argKey.getOptionalFinish() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSessionBySecProxyIdx( IGiKbAuthorization Authorization,
		UUID argSecProxyId )
	{
		GiKbBuffSecSessionBySecProxyIdxKey key = (GiKbBuffSecSessionBySecProxyIdxKey)schema.getGiKbBuffFactory().getFactorySecSession().newBySecProxyIdxKey();
		key.setOptionalSecProxyId( argSecProxyId );
		deleteSecSessionBySecProxyIdx( Authorization, key );
	}

	@Override
	public void deleteSecSessionBySecProxyIdx( IGiKbAuthorization Authorization,
		IGiKbSecSessionBySecProxyIdxKey argKey )
	{
		GiKbBuffSecSession cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalSecProxyId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecSession> matchSet = new LinkedList<GiKbBuffSecSession>();
		Iterator<GiKbBuffSecSession> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecSession> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecSession)(schema.getTableSecSession().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSessionId() ));
			deleteSecSession( Authorization, cur );
		}
	}
}
