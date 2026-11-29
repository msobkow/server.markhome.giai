
// Description: Java 25 in-memory RAM DbIO implementation for ToolSet.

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
 *	GiKbRamToolSetTable in-memory RAM DbIO implementation
 *	for ToolSet.
 */
public class GiKbRamToolSetTable
	implements IGiKbToolSetTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffToolSet > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffToolSet >();
	private Map< GiKbBuffToolSetByNameIdxKey,
			GiKbBuffToolSet > dictByNameIdx
		= new HashMap< GiKbBuffToolSetByNameIdxKey,
			GiKbBuffToolSet >();
	private Map< GiKbBuffToolSetByTool0IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool0Idx
		= new HashMap< GiKbBuffToolSetByTool0IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool1Idx
		= new HashMap< GiKbBuffToolSetByTool1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool2Idx
		= new HashMap< GiKbBuffToolSetByTool2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool3IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool3Idx
		= new HashMap< GiKbBuffToolSetByTool3IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool4IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool4Idx
		= new HashMap< GiKbBuffToolSetByTool4IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool5IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool5Idx
		= new HashMap< GiKbBuffToolSetByTool5IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool6IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool6Idx
		= new HashMap< GiKbBuffToolSetByTool6IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();
	private Map< GiKbBuffToolSetByTool7IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >> dictByTool7Idx
		= new HashMap< GiKbBuffToolSetByTool7IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffToolSet >>();

	public GiKbRamToolSetTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffToolSet ensureRec(IGiKbToolSet rec) {
		return (((GiKbBuffToolSetFactoryService)(schema.getGiKbBuffFactory().getFactoryToolSet())).ensureRec(rec));
	}

	@Override
	public IGiKbToolSet createToolSet( IGiKbAuthorization Authorization,
		IGiKbToolSet iBuff )
	{
		final String S_ProcName = "createToolSet";
		
		GiKbBuffToolSet Buff = (GiKbBuffToolSet)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextToolSetIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffToolSetByNameIdxKey keyNameIdx = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffToolSetByTool0IdxKey keyTool0Idx = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();
		keyTool0Idx.setRequiredToolId0( Buff.getRequiredToolId0() );

		GiKbBuffToolSetByTool1IdxKey keyTool1Idx = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();
		keyTool1Idx.setOptionalToolId1( Buff.getOptionalToolId1() );

		GiKbBuffToolSetByTool2IdxKey keyTool2Idx = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();
		keyTool2Idx.setOptionalToolId2( Buff.getOptionalToolId2() );

		GiKbBuffToolSetByTool3IdxKey keyTool3Idx = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();
		keyTool3Idx.setOptionalToolId3( Buff.getOptionalToolId3() );

		GiKbBuffToolSetByTool4IdxKey keyTool4Idx = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();
		keyTool4Idx.setOptionalToolId4( Buff.getOptionalToolId4() );

		GiKbBuffToolSetByTool5IdxKey keyTool5Idx = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();
		keyTool5Idx.setOptionalToolId5( Buff.getOptionalToolId5() );

		GiKbBuffToolSetByTool6IdxKey keyTool6Idx = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();
		keyTool6Idx.setOptionalToolId6( Buff.getOptionalToolId6() );

		GiKbBuffToolSetByTool7IdxKey keyTool7Idx = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();
		keyTool7Idx.setOptionalToolId7( Buff.getOptionalToolId7() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ToolSetName",
				"ToolSetName",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTool().readDerivedByIdIdx( Authorization,
						Buff.getRequiredToolId0() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"Lookup",
						"Tool0",
						"Tool0",
						"Tool",
						"Tool",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool0Idx;
		if( dictByTool0Idx.containsKey( keyTool0Idx ) ) {
			subdictTool0Idx = dictByTool0Idx.get( keyTool0Idx );
		}
		else {
			subdictTool0Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool0Idx.put( keyTool0Idx, subdictTool0Idx );
		}
		subdictTool0Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool1Idx;
		if( dictByTool1Idx.containsKey( keyTool1Idx ) ) {
			subdictTool1Idx = dictByTool1Idx.get( keyTool1Idx );
		}
		else {
			subdictTool1Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool1Idx.put( keyTool1Idx, subdictTool1Idx );
		}
		subdictTool1Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool2Idx;
		if( dictByTool2Idx.containsKey( keyTool2Idx ) ) {
			subdictTool2Idx = dictByTool2Idx.get( keyTool2Idx );
		}
		else {
			subdictTool2Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool2Idx.put( keyTool2Idx, subdictTool2Idx );
		}
		subdictTool2Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool3Idx;
		if( dictByTool3Idx.containsKey( keyTool3Idx ) ) {
			subdictTool3Idx = dictByTool3Idx.get( keyTool3Idx );
		}
		else {
			subdictTool3Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool3Idx.put( keyTool3Idx, subdictTool3Idx );
		}
		subdictTool3Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool4Idx;
		if( dictByTool4Idx.containsKey( keyTool4Idx ) ) {
			subdictTool4Idx = dictByTool4Idx.get( keyTool4Idx );
		}
		else {
			subdictTool4Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool4Idx.put( keyTool4Idx, subdictTool4Idx );
		}
		subdictTool4Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool5Idx;
		if( dictByTool5Idx.containsKey( keyTool5Idx ) ) {
			subdictTool5Idx = dictByTool5Idx.get( keyTool5Idx );
		}
		else {
			subdictTool5Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool5Idx.put( keyTool5Idx, subdictTool5Idx );
		}
		subdictTool5Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool6Idx;
		if( dictByTool6Idx.containsKey( keyTool6Idx ) ) {
			subdictTool6Idx = dictByTool6Idx.get( keyTool6Idx );
		}
		else {
			subdictTool6Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool6Idx.put( keyTool6Idx, subdictTool6Idx );
		}
		subdictTool6Idx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool7Idx;
		if( dictByTool7Idx.containsKey( keyTool7Idx ) ) {
			subdictTool7Idx = dictByTool7Idx.get( keyTool7Idx );
		}
		else {
			subdictTool7Idx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool7Idx.put( keyTool7Idx, subdictTool7Idx );
		}
		subdictTool7Idx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbToolSet.CLASS_CODE) {
				GiKbBuffToolSet retbuff = ((GiKbBuffToolSet)(schema.getGiKbBuffFactory().getFactoryToolSet().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbToolSet readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerived";
		IGiKbToolSet buff;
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
	public IGiKbToolSet lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamToolSet.lockDerived";
		IGiKbToolSet buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbToolSet[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamToolSet.readAllDerived";
		IGiKbToolSet[] retList = new IGiKbToolSet[ dictByPKey.values().size() ];
		Iterator< GiKbBuffToolSet > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbToolSet readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByNameIdx";
		GiKbBuffToolSetByNameIdxKey key = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();

		key.setRequiredName( Name );
		IGiKbToolSet buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool0Idx( IGiKbAuthorization Authorization,
		short ToolId0 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool0Idx";
		GiKbBuffToolSetByTool0IdxKey key = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();

		key.setRequiredToolId0( ToolId0 );
		IGiKbToolSet[] recArray;
		if( dictByTool0Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool0Idx
				= dictByTool0Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool0Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool0Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool0Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool0Idx.put( key, subdictTool0Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool1Idx( IGiKbAuthorization Authorization,
		Short ToolId1 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool1Idx";
		GiKbBuffToolSetByTool1IdxKey key = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();

		key.setOptionalToolId1( ToolId1 );
		IGiKbToolSet[] recArray;
		if( dictByTool1Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool1Idx
				= dictByTool1Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool1Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool1Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool1Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool1Idx.put( key, subdictTool1Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool2Idx( IGiKbAuthorization Authorization,
		Short ToolId2 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool2Idx";
		GiKbBuffToolSetByTool2IdxKey key = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();

		key.setOptionalToolId2( ToolId2 );
		IGiKbToolSet[] recArray;
		if( dictByTool2Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool2Idx
				= dictByTool2Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool2Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool2Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool2Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool2Idx.put( key, subdictTool2Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool3Idx( IGiKbAuthorization Authorization,
		Short ToolId3 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool3Idx";
		GiKbBuffToolSetByTool3IdxKey key = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();

		key.setOptionalToolId3( ToolId3 );
		IGiKbToolSet[] recArray;
		if( dictByTool3Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool3Idx
				= dictByTool3Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool3Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool3Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool3Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool3Idx.put( key, subdictTool3Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool4Idx( IGiKbAuthorization Authorization,
		Short ToolId4 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool4Idx";
		GiKbBuffToolSetByTool4IdxKey key = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();

		key.setOptionalToolId4( ToolId4 );
		IGiKbToolSet[] recArray;
		if( dictByTool4Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool4Idx
				= dictByTool4Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool4Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool4Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool4Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool4Idx.put( key, subdictTool4Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool5Idx( IGiKbAuthorization Authorization,
		Short ToolId5 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool5Idx";
		GiKbBuffToolSetByTool5IdxKey key = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();

		key.setOptionalToolId5( ToolId5 );
		IGiKbToolSet[] recArray;
		if( dictByTool5Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool5Idx
				= dictByTool5Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool5Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool5Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool5Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool5Idx.put( key, subdictTool5Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool6Idx( IGiKbAuthorization Authorization,
		Short ToolId6 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool6Idx";
		GiKbBuffToolSetByTool6IdxKey key = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();

		key.setOptionalToolId6( ToolId6 );
		IGiKbToolSet[] recArray;
		if( dictByTool6Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool6Idx
				= dictByTool6Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool6Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool6Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool6Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool6Idx.put( key, subdictTool6Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet[] readDerivedByTool7Idx( IGiKbAuthorization Authorization,
		Short ToolId7 )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByTool7Idx";
		GiKbBuffToolSetByTool7IdxKey key = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();

		key.setOptionalToolId7( ToolId7 );
		IGiKbToolSet[] recArray;
		if( dictByTool7Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool7Idx
				= dictByTool7Idx.get( key );
			recArray = new IGiKbToolSet[ subdictTool7Idx.size() ];
			Iterator< GiKbBuffToolSet > iter = subdictTool7Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdictTool7Idx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool7Idx.put( key, subdictTool7Idx );
			recArray = new IGiKbToolSet[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbToolSet readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamToolSet.readDerivedByIdIdx() ";
		IGiKbToolSet buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbToolSet readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamToolSet.readRec";
		IGiKbToolSet buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbToolSet.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbToolSet lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbToolSet buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbToolSet.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbToolSet[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamToolSet.readAllRec";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByIdIdx() ";
		IGiKbToolSet buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
			return( (IGiKbToolSet)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbToolSet readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByNameIdx() ";
		IGiKbToolSet buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
			return( (IGiKbToolSet)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbToolSet[] readRecByTool0Idx( IGiKbAuthorization Authorization,
		short ToolId0 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool0Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool0Idx( Authorization,
			ToolId0 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool1Idx( IGiKbAuthorization Authorization,
		Short ToolId1 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool1Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool1Idx( Authorization,
			ToolId1 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool2Idx( IGiKbAuthorization Authorization,
		Short ToolId2 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool2Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool2Idx( Authorization,
			ToolId2 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool3Idx( IGiKbAuthorization Authorization,
		Short ToolId3 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool3Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool3Idx( Authorization,
			ToolId3 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool4Idx( IGiKbAuthorization Authorization,
		Short ToolId4 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool4Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool4Idx( Authorization,
			ToolId4 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool5Idx( IGiKbAuthorization Authorization,
		Short ToolId5 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool5Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool5Idx( Authorization,
			ToolId5 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool6Idx( IGiKbAuthorization Authorization,
		Short ToolId6 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool6Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool6Idx( Authorization,
			ToolId6 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	@Override
	public IGiKbToolSet[] readRecByTool7Idx( IGiKbAuthorization Authorization,
		Short ToolId7 )
	{
		final String S_ProcName = "GiKbRamToolSet.readRecByTool7Idx() ";
		IGiKbToolSet buff;
		ArrayList<IGiKbToolSet> filteredList = new ArrayList<IGiKbToolSet>();
		IGiKbToolSet[] buffList = readDerivedByTool7Idx( Authorization,
			ToolId7 );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbToolSet.CLASS_CODE ) ) {
				filteredList.add( (IGiKbToolSet)buff );
			}
		}
		return( filteredList.toArray( new IGiKbToolSet[0] ) );
	}

	public IGiKbToolSet updateToolSet( IGiKbAuthorization Authorization,
		IGiKbToolSet iBuff )
	{
		GiKbBuffToolSet Buff = (GiKbBuffToolSet)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffToolSet existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateToolSet",
				"Existing record not found",
				"Existing record not found",
				"ToolSet",
				"ToolSet",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateToolSet",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffToolSetByNameIdxKey existingKeyNameIdx = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffToolSetByNameIdxKey newKeyNameIdx = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffToolSetByTool0IdxKey existingKeyTool0Idx = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();
		existingKeyTool0Idx.setRequiredToolId0( existing.getRequiredToolId0() );

		GiKbBuffToolSetByTool0IdxKey newKeyTool0Idx = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();
		newKeyTool0Idx.setRequiredToolId0( Buff.getRequiredToolId0() );

		GiKbBuffToolSetByTool1IdxKey existingKeyTool1Idx = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();
		existingKeyTool1Idx.setOptionalToolId1( existing.getOptionalToolId1() );

		GiKbBuffToolSetByTool1IdxKey newKeyTool1Idx = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();
		newKeyTool1Idx.setOptionalToolId1( Buff.getOptionalToolId1() );

		GiKbBuffToolSetByTool2IdxKey existingKeyTool2Idx = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();
		existingKeyTool2Idx.setOptionalToolId2( existing.getOptionalToolId2() );

		GiKbBuffToolSetByTool2IdxKey newKeyTool2Idx = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();
		newKeyTool2Idx.setOptionalToolId2( Buff.getOptionalToolId2() );

		GiKbBuffToolSetByTool3IdxKey existingKeyTool3Idx = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();
		existingKeyTool3Idx.setOptionalToolId3( existing.getOptionalToolId3() );

		GiKbBuffToolSetByTool3IdxKey newKeyTool3Idx = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();
		newKeyTool3Idx.setOptionalToolId3( Buff.getOptionalToolId3() );

		GiKbBuffToolSetByTool4IdxKey existingKeyTool4Idx = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();
		existingKeyTool4Idx.setOptionalToolId4( existing.getOptionalToolId4() );

		GiKbBuffToolSetByTool4IdxKey newKeyTool4Idx = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();
		newKeyTool4Idx.setOptionalToolId4( Buff.getOptionalToolId4() );

		GiKbBuffToolSetByTool5IdxKey existingKeyTool5Idx = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();
		existingKeyTool5Idx.setOptionalToolId5( existing.getOptionalToolId5() );

		GiKbBuffToolSetByTool5IdxKey newKeyTool5Idx = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();
		newKeyTool5Idx.setOptionalToolId5( Buff.getOptionalToolId5() );

		GiKbBuffToolSetByTool6IdxKey existingKeyTool6Idx = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();
		existingKeyTool6Idx.setOptionalToolId6( existing.getOptionalToolId6() );

		GiKbBuffToolSetByTool6IdxKey newKeyTool6Idx = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();
		newKeyTool6Idx.setOptionalToolId6( Buff.getOptionalToolId6() );

		GiKbBuffToolSetByTool7IdxKey existingKeyTool7Idx = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();
		existingKeyTool7Idx.setOptionalToolId7( existing.getOptionalToolId7() );

		GiKbBuffToolSetByTool7IdxKey newKeyTool7Idx = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();
		newKeyTool7Idx.setOptionalToolId7( Buff.getOptionalToolId7() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateToolSet",
					"ToolSetName",
					"ToolSetName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTool().readDerivedByIdIdx( Authorization,
						Buff.getRequiredToolId0() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateToolSet",
						"Lookup",
						"Lookup",
						"Tool0",
						"Tool0",
						"Tool",
						"Tool",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByTool0Idx.get( existingKeyTool0Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool0Idx.containsKey( newKeyTool0Idx ) ) {
			subdict = dictByTool0Idx.get( newKeyTool0Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool0Idx.put( newKeyTool0Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool1Idx.get( existingKeyTool1Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool1Idx.containsKey( newKeyTool1Idx ) ) {
			subdict = dictByTool1Idx.get( newKeyTool1Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool1Idx.put( newKeyTool1Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool2Idx.get( existingKeyTool2Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool2Idx.containsKey( newKeyTool2Idx ) ) {
			subdict = dictByTool2Idx.get( newKeyTool2Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool2Idx.put( newKeyTool2Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool3Idx.get( existingKeyTool3Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool3Idx.containsKey( newKeyTool3Idx ) ) {
			subdict = dictByTool3Idx.get( newKeyTool3Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool3Idx.put( newKeyTool3Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool4Idx.get( existingKeyTool4Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool4Idx.containsKey( newKeyTool4Idx ) ) {
			subdict = dictByTool4Idx.get( newKeyTool4Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool4Idx.put( newKeyTool4Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool5Idx.get( existingKeyTool5Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool5Idx.containsKey( newKeyTool5Idx ) ) {
			subdict = dictByTool5Idx.get( newKeyTool5Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool5Idx.put( newKeyTool5Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool6Idx.get( existingKeyTool6Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool6Idx.containsKey( newKeyTool6Idx ) ) {
			subdict = dictByTool6Idx.get( newKeyTool6Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool6Idx.put( newKeyTool6Idx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTool7Idx.get( existingKeyTool7Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTool7Idx.containsKey( newKeyTool7Idx ) ) {
			subdict = dictByTool7Idx.get( newKeyTool7Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffToolSet >();
			dictByTool7Idx.put( newKeyTool7Idx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteToolSet( IGiKbAuthorization Authorization,
		IGiKbToolSet iBuff )
	{
		final String S_ProcName = "GiKbRamToolSetTable.deleteToolSet() ";
		GiKbBuffToolSet Buff = (GiKbBuffToolSet)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffToolSet existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteToolSet",
				pkey );
		}
		GiKbBuffToolSetByNameIdxKey keyNameIdx = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffToolSetByTool0IdxKey keyTool0Idx = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();
		keyTool0Idx.setRequiredToolId0( existing.getRequiredToolId0() );

		GiKbBuffToolSetByTool1IdxKey keyTool1Idx = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();
		keyTool1Idx.setOptionalToolId1( existing.getOptionalToolId1() );

		GiKbBuffToolSetByTool2IdxKey keyTool2Idx = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();
		keyTool2Idx.setOptionalToolId2( existing.getOptionalToolId2() );

		GiKbBuffToolSetByTool3IdxKey keyTool3Idx = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();
		keyTool3Idx.setOptionalToolId3( existing.getOptionalToolId3() );

		GiKbBuffToolSetByTool4IdxKey keyTool4Idx = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();
		keyTool4Idx.setOptionalToolId4( existing.getOptionalToolId4() );

		GiKbBuffToolSetByTool5IdxKey keyTool5Idx = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();
		keyTool5Idx.setOptionalToolId5( existing.getOptionalToolId5() );

		GiKbBuffToolSetByTool6IdxKey keyTool6Idx = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();
		keyTool6Idx.setOptionalToolId6( existing.getOptionalToolId6() );

		GiKbBuffToolSetByTool7IdxKey keyTool7Idx = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();
		keyTool7Idx.setOptionalToolId7( existing.getOptionalToolId7() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByToolSetIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteToolSet",
				"Lookup",
				"Lookup",
				"ToolSet",
				"ToolSet",
				"GenItem",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffToolSet > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByTool0Idx.get( keyTool0Idx );
		subdict.remove( pkey );

		subdict = dictByTool1Idx.get( keyTool1Idx );
		subdict.remove( pkey );

		subdict = dictByTool2Idx.get( keyTool2Idx );
		subdict.remove( pkey );

		subdict = dictByTool3Idx.get( keyTool3Idx );
		subdict.remove( pkey );

		subdict = dictByTool4Idx.get( keyTool4Idx );
		subdict.remove( pkey );

		subdict = dictByTool5Idx.get( keyTool5Idx );
		subdict.remove( pkey );

		subdict = dictByTool6Idx.get( keyTool6Idx );
		subdict.remove( pkey );

		subdict = dictByTool7Idx.get( keyTool7Idx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteToolSetByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffToolSet cur;
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByNameIdx( IGiKbAuthorization Authorization,
		String argName )
	{
		GiKbBuffToolSetByNameIdxKey key = (GiKbBuffToolSetByNameIdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteToolSetByNameIdx( Authorization, key );
	}

	@Override
	public void deleteToolSetByNameIdx( IGiKbAuthorization Authorization,
		IGiKbToolSetByNameIdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool0Idx( IGiKbAuthorization Authorization,
		short argToolId0 )
	{
		GiKbBuffToolSetByTool0IdxKey key = (GiKbBuffToolSetByTool0IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool0IdxKey();
		key.setRequiredToolId0( argToolId0 );
		deleteToolSetByTool0Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool0Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool0IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool1Idx( IGiKbAuthorization Authorization,
		Short argToolId1 )
	{
		GiKbBuffToolSetByTool1IdxKey key = (GiKbBuffToolSetByTool1IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool1IdxKey();
		key.setOptionalToolId1( argToolId1 );
		deleteToolSetByTool1Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool1Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool1IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId1() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool2Idx( IGiKbAuthorization Authorization,
		Short argToolId2 )
	{
		GiKbBuffToolSetByTool2IdxKey key = (GiKbBuffToolSetByTool2IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool2IdxKey();
		key.setOptionalToolId2( argToolId2 );
		deleteToolSetByTool2Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool2Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool2IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId2() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool3Idx( IGiKbAuthorization Authorization,
		Short argToolId3 )
	{
		GiKbBuffToolSetByTool3IdxKey key = (GiKbBuffToolSetByTool3IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool3IdxKey();
		key.setOptionalToolId3( argToolId3 );
		deleteToolSetByTool3Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool3Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool3IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId3() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool4Idx( IGiKbAuthorization Authorization,
		Short argToolId4 )
	{
		GiKbBuffToolSetByTool4IdxKey key = (GiKbBuffToolSetByTool4IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool4IdxKey();
		key.setOptionalToolId4( argToolId4 );
		deleteToolSetByTool4Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool4Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool4IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId4() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool5Idx( IGiKbAuthorization Authorization,
		Short argToolId5 )
	{
		GiKbBuffToolSetByTool5IdxKey key = (GiKbBuffToolSetByTool5IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool5IdxKey();
		key.setOptionalToolId5( argToolId5 );
		deleteToolSetByTool5Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool5Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool5IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId5() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool6Idx( IGiKbAuthorization Authorization,
		Short argToolId6 )
	{
		GiKbBuffToolSetByTool6IdxKey key = (GiKbBuffToolSetByTool6IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool6IdxKey();
		key.setOptionalToolId6( argToolId6 );
		deleteToolSetByTool6Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool6Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool6IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId6() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}

	@Override
	public void deleteToolSetByTool7Idx( IGiKbAuthorization Authorization,
		Short argToolId7 )
	{
		GiKbBuffToolSetByTool7IdxKey key = (GiKbBuffToolSetByTool7IdxKey)schema.getGiKbBuffFactory().getFactoryToolSet().newByTool7IdxKey();
		key.setOptionalToolId7( argToolId7 );
		deleteToolSetByTool7Idx( Authorization, key );
	}

	@Override
	public void deleteToolSetByTool7Idx( IGiKbAuthorization Authorization,
		IGiKbToolSetByTool7IdxKey argKey )
	{
		GiKbBuffToolSet cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalToolId7() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffToolSet> matchSet = new LinkedList<GiKbBuffToolSet>();
		Iterator<GiKbBuffToolSet> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffToolSet> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffToolSet)(schema.getTableToolSet().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteToolSet( Authorization, cur );
		}
	}
}
