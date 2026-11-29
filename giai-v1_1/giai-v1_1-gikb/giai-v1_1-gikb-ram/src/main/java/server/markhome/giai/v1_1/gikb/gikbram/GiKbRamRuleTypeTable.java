
// Description: Java 25 in-memory RAM DbIO implementation for RuleType.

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
 *	GiKbRamRuleTypeTable in-memory RAM DbIO implementation
 *	for RuleType.
 */
public class GiKbRamRuleTypeTable
	implements IGiKbRuleTypeTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffRuleType > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffRuleType >();
	private Map< GiKbBuffRuleTypeByNameIdxKey,
			GiKbBuffRuleType > dictByNameIdx
		= new HashMap< GiKbBuffRuleTypeByNameIdxKey,
			GiKbBuffRuleType >();

	public GiKbRamRuleTypeTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffRuleType ensureRec(IGiKbRuleType rec) {
		return (((GiKbBuffRuleTypeFactoryService)(schema.getGiKbBuffFactory().getFactoryRuleType())).ensureRec(rec));
	}

	@Override
	public IGiKbRuleType createRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		final String S_ProcName = "createRuleType";
		
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextRuleTypeIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffRuleTypeByNameIdxKey keyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RuleTypeName",
				"RuleTypeName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbRuleType.CLASS_CODE) {
				GiKbBuffRuleType retbuff = ((GiKbBuffRuleType)(schema.getGiKbBuffFactory().getFactoryRuleType().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbRuleType readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerived";
		IGiKbRuleType buff;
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
	public IGiKbRuleType lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.lockDerived";
		IGiKbRuleType buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamRuleType.readAllDerived";
		IGiKbRuleType[] retList = new IGiKbRuleType[ dictByPKey.values().size() ];
		Iterator< GiKbBuffRuleType > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbRuleType readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerivedByNameIdx";
		GiKbBuffRuleTypeByNameIdxKey key = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();

		key.setRequiredName( Name );
		IGiKbRuleType buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerivedByIdIdx() ";
		IGiKbRuleType buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.readRec";
		IGiKbRuleType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbRuleType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamRuleType.readAllRec";
		IGiKbRuleType buff;
		ArrayList<IGiKbRuleType> filteredList = new ArrayList<IGiKbRuleType>();
		IGiKbRuleType[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbRuleType[0] ) );
	}

	@Override
	public IGiKbRuleType readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamRuleType.readRecByIdIdx() ";
		IGiKbRuleType buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
			return( (IGiKbRuleType)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbRuleType readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleType.readRecByNameIdx() ";
		IGiKbRuleType buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
			return( (IGiKbRuleType)buff );
		}
		else {
			return( null );
		}
	}

	public IGiKbRuleType updateRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffRuleType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateRuleType",
				"Existing record not found",
				"Existing record not found",
				"RuleType",
				"RuleType",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateRuleType",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffRuleTypeByNameIdxKey existingKeyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffRuleTypeByNameIdxKey newKeyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateRuleType",
					"RuleTypeName",
					"RuleTypeName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffRuleType > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		final String S_ProcName = "GiKbRamRuleTypeTable.deleteRuleType() ";
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffRuleType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteRuleType",
				pkey );
		}
		GiKbBuffRuleTypeByNameIdxKey keyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteRuleType",
				"Lookup",
				"Lookup",
				"RuleType",
				"RuleType",
				"GenItem",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffRuleType > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteRuleTypeByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffRuleType cur;
		LinkedList<GiKbBuffRuleType> matchSet = new LinkedList<GiKbBuffRuleType>();
		Iterator<GiKbBuffRuleType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleType)(schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteRuleType( Authorization, cur );
		}
	}

	@Override
	public void deleteRuleTypeByNameIdx( IGiKbAuthorization Authorization,
		String argName )
	{
		GiKbBuffRuleTypeByNameIdxKey key = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteRuleTypeByNameIdx( Authorization, key );
	}

	@Override
	public void deleteRuleTypeByNameIdx( IGiKbAuthorization Authorization,
		IGiKbRuleTypeByNameIdxKey argKey )
	{
		GiKbBuffRuleType cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffRuleType> matchSet = new LinkedList<GiKbBuffRuleType>();
		Iterator<GiKbBuffRuleType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleType)(schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteRuleType( Authorization, cur );
		}
	}
}
